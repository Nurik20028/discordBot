package com.subscription.discordbot.discord;
import jakarta.annotation.PostConstruct;    //метод вызовется после создания компонента.
import net.dv8tion.jda.api.JDA;             // Объект этого типа представляет собой само соединение с Discord
import net.dv8tion.jda.api.JDABuilder;      //для настройки бота перед запуском: здесь вы указываете токен, права доступа
import org.springframework.beans.factory.annotation.Value;      //Позволяет вытаскивать данные из внешних источников
import org.springframework.stereotype.Component; //Spring создаст объект сам.

@Component
public class DiscordClient {
    private JDA jda; // бот

    @Value("${discord.token}")
    private String token;

    @PostConstruct
    public void start() throws InterruptedException {
        this.jda = JDABuilder.createDefault(token).build().awaitReady(); // ждём, пока бот реально залогинится
    }
    public JDA getJda() {
        return jda;
    }
}
//--Автоматически достает секретный токен.
//Безопасно запускает бота и ждет, пока он точно подключится.
//Позволяет другим частям программы пользоваться этим ботом.--//