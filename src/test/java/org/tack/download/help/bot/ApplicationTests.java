package org.tack.download.help.bot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;

@SpringBootTest(properties = "bot.token=test-token")
@ImportAutoConfiguration(exclude = {
		org.telegram.telegrambots.longpolling.starter.TelegramBotStarterConfiguration.class
})
class ApplicationTests {

	@Test
	void contextLoads() {
	}
}