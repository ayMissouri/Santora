package dev.santora.engine;

import net.fabricmc.fabric.api.client.sound.v1.FabricSoundInstance;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;

import java.util.concurrent.CompletableFuture;

public class SantoraSoundInstance extends AbstractSoundInstance implements TickableSoundInstance, FabricSoundInstance {

	private final Sound forcedSound;
	private boolean stopped;
	private long seekMillis;

	public SantoraSoundInstance(Identifier eventId, Sound forcedSound) {
		super(eventId, SoundSource.MUSIC, SoundInstance.createUnseededRandom());
		this.forcedSound = forcedSound;

		this.sound = forcedSound;

		this.volume = 1.0f;
		this.pitch = 1.0f;
		this.relative = true;
		this.attenuation = SoundInstance.Attenuation.NONE;
		this.looping = false;
		this.delay = 0;
	}

	// Minecraft keeps renaming the method that picks a random track, so instead of overriding it
	// I just ignore whatever it picked and always hand back the track that was asked for.
	@Override
	public Sound getSound() {
		return forcedSound;
	}

	@Override
	public float getVolume() {
		return this.volume * forcedSound.getVolume().sample(this.random);
	}

	@Override
	public float getPitch() {
		return this.pitch * forcedSound.getPitch().sample(this.random);
	}

	@Override
	public boolean canStartSilent() {
		return true;
	}

	@Override
	public boolean isStopped() {
		return stopped;
	}

	@Override
	public void tick() {}

	public void setGain(float gain) {
		this.volume = gain < 0f ? 0f : (gain > 1f ? 1f : gain);
	}

	public float gain() {
		return this.volume;
	}

	public void markStopped() {
		this.stopped = true;
	}

	public Sound forcedSound() {
		return forcedSound;
	}

	public void setSeekMillis(long millis) {
		this.seekMillis = millis < 0 ? 0 : millis;
	}

	public long seekMillis() {
		return seekMillis;
	}

	@Override
	public CompletableFuture<AudioStream> getAudioStream(SoundBufferLibrary loader, Identifier id, boolean repeatInstantly) {
		CompletableFuture<AudioStream> stream = loader.getStream(id, repeatInstantly);
		if (seekMillis <= 0) {
			return stream;
		}
		long skip = seekMillis;
		return stream.thenApply(delegate -> new SeekingAudioStream(delegate, skip));
	}
}
