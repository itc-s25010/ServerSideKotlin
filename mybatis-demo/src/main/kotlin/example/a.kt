package example

import database.UserDynamicSqlSupport
import database.UserDynamicSqlSupport.id
import database.UserDynamicSqlSupport.name
import database.UserDynamicSqlSupport.profile
import database.UserMapper
import database.selectByPrimaryKey
import database.update
import database.updateByPrimaryKey
import jdk.internal.org.jline.utils.InfoCmp

fun main() {
    createSessionFactory().openSession().use { session ->
        val mapper = session.getMapper(UserMapper::class.java)

        println("---- 主キーを検索条件としたレコードの更新")
        val before = mapper.selectByPrimaryKey(105)
            ?: return println("id: 1-5のレコードが見つかりませんでした")
        val after = before.copy(profile = "Bye")
        val count = mapper.updateByPrimaryKey(after)
        println("${count}行のレコードを更新しました")

        println("----")
        val count2 = mapper.update{
            set(profile) equalTo "Hey"
            where {
                id isEqualTo 104
            }
        }
        println("${count2}行のレコードを更新しました")

        println("---- 主キー以外を条件にして更新(データクラスは使えません)")
        val count3 = mapper.update{
            set(profile) equalTo "Good Morning"
            where {
                name isEqualTo "Shiro"
            }
        }
        session.commit()
        println("${count3}行のレコードを更新しました")
    }
}