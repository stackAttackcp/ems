package com.fportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 启动程序
 * 
 * @author ruoyi
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class FportalApplication
{
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(FportalApplication.class, args);
//        System.out.println("(♥◠‿◠)ﾉﾞ  Fportal启动成功   ლ(´ڡ`ლ)ﾞ  \n" +
//                " .-------.       ____     __        \n" +
//                " |  _ _   \\      \\   \\   /  /    \n" +
//                " | ( ' )  |       \\  _. /  '       \n" +
//                " |(_ o _) /        _( )_ .'         \n" +
//                " | (_,_).' __  ___(_ o _)'          \n" +
//                " |  |\\ \\  |  ||   |(_,_)'         \n" +
//                " |  | \\ `'   /|   `-'  /           \n" +
//                " |  |  \\    /  \\      /           \n" +
//                " ''-'   `'-'    `-..-'              ");
        String[] fpPattern = {
                "@@@@@ @@@@@@",
                "@     @    @",
                "@     @    @",
                "@@@@@ @@@@@@",
                "@     @     ",
                "@     @     ",
                "@     @     ",
                "@     @     ",
                "@     @     "
        };

        for (String line : fpPattern) {
            System.out.println(line);
        }
        System.out.println("(♥◠‿◠)ﾉﾞ  Fportal启动成功   ლ(´ڡ`ლ)ﾞ");
    }
}
