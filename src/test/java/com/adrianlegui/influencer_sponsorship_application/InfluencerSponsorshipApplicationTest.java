package com.adrianlegui.influencer_sponsorship_application;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class InfluencerSponsorshipApplicationTest {

	@Test
	void contextLoads() {
		// Verifies Spring context initializes successfully
		assertTrue(true);
	}

	@Test
	void mainMethodExecutesWithoutError() {
		// Test that main method can be called without throwing exceptions
		assertDoesNotThrow(() -> {
			InfluencerSponsorshipApplication.main(new String[] {});
		});
	}

	@Test
	void applicationClassIsInstantiable() {
		// Verify the application class can be instantiated
		assertDoesNotThrow(() -> {
			InfluencerSponsorshipApplication app = new InfluencerSponsorshipApplication();
			assertNotNull(app);
		});
	}
}
