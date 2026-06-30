package jp.ac.it_college.std.s25010.kotlin.book.manager.presentation.config

import jp.ac.it_college.std.s25010.kotlin.book.manager.application.service.AuthenticationService
import jp.ac.it_college.std.s25010.kotlin.book.manager.application.service.security.BookManagerUserDetailsService
import jp.ac.it_college.std.s25010.kotlin.book.manager.domain.type.RoleType
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.annotation.Order
import org.springframework.http.HttpStatus
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.AuthenticationEntryPoint
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.access.AccessDeniedHandler
import org.springframework.security.web.authentication.AuthenticationFailureHandler
import org.springframework.security.web.authentication.AuthenticationSuccessHandler
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.UrlBasedCorsConfigurationSource

@Configuration
@EnableWebSecurity
class SecurityConfig(
    private val authenticationService: AuthenticationService,
) {
    @Bean
    @Order(1)
    fun configure(http: HttpSecurity): SecurityFilterChain {
        http {
            securityMatcher("/**")
            authorizeHttpRequests {
                authorize("/admin/**", hasAuthority(RoleType.ADMIN.name))
                authorize(anyRequest, authenticated)
            }
            formLogin {
                loginProcessingUrl = "/login"
                usernameParameter = "email"
                passwordParameter = "pass"
                permitAll = true
                authenticationSuccessHandler = AuthenticationSuccessHandler{
                    _, response, _ -> response.status = HttpStatus.OK.value()
                }
                authenticationFailureHandler = AuthenticationFailureHandler {
                    _, response, _ -> response.status = HttpStatus.UNAUTHORIZED.value()
                }
            }

            logout {
                logoutUrl = "/logout"
                permitAll = true
                logoutSuccessHandler = LogoutSuccessHandler {
                    _, response, _ -> response.status = HttpStatus.OK.value()
                }
            }

            csrf{ disable() }

            exceptionHandling {
                authenticationEntryPoint = AuthenticationEntryPoint{
                    _, response, _ -> response.status = HttpStatus.UNAUTHORIZED.value()
                }
                accessDeniedHandler = AccessDeniedHandler {
                    _, response, _ -> response.status = HttpStatus.FORBIDDEN.value()
                }
            }
        }
        return http.build()
    }

    @Bean
    fun userDetailsService(): UserDetailsService{
        return BookManagerUserDetailsService(authenticationService)
    }

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        return Argon2PasswordEncoder(16, 32, 1, 19456, 2)
    }

    @Bean
    fun corsConfiguration(): UrlBasedCorsConfigurationSource{
        val configuration = CorsConfiguration().apply {
            allowedMethods = listOf(CorsConfiguration.ALL)
            allowedHeaders = listOf(CorsConfiguration.ALL)
            allowedOrigins = listOf(
                "http://localhost:8081",
            )
            allowCredentials = true
        }
        return UrlBasedCorsConfigurationSource().apply {
            registerCorsConfiguration("/**", configuration)
        }
    }
}