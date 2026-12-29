package quickvoice;

import com.mojang.blaze3d.platform.InputConstants;
import de.maxhenkel.voicechat.VoicechatClient;
import de.maxhenkel.voicechat.config.ClientConfig;
import de.maxhenkel.voicechat.voice.common.AudioUtils;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class QuickVoiceSetup implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		KeyMapping.Category category = KeyMapping.Category.register(
				Identifier.fromNamespaceAndPath("voicechat_quick_setup", "main"));
		KeyMapping key = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.voicechat_quick_setup.apply", InputConstants.KEY_SEMICOLON, category));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (key.consumeClick()) {
				// Internal field: the public API (getClientConfig) is read-only.
				ClientConfig config = VoicechatClient.CLIENT_CONFIG;
				// On if all three are already applied, so it also works after a restart.
				boolean active = !config.vad.get() && !config.denoiser.get()
						&& config.voiceActivationThreshold.get() == AudioUtils.LOWEST_DB;
				// The microphone thread reads these on every audio frame, so they apply at once.
				// The threshold stays as it is when turning off: automatic activation ignores it.
				if (!active) {
					config.voiceActivationThreshold.set(AudioUtils.LOWEST_DB);
				}
				config.vad.set(active);
				config.denoiser.set(active).save();
				if (client.player != null) {
					client.player.sendOverlayMessage(Component.translatable(active
							? "message.voicechat_quick_setup.off"
							: "message.voicechat_quick_setup.on"));
				}
			}
		});
	}
}
