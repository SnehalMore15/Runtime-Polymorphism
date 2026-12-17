package RunTimePolymorphism;

class MediaPlayer {

	void play() {
		System.out.println("Playing media");
	}
}

class MusicPlayer extends MediaPlayer {

	@Override
	void play() {
		System.out.println("Playing music");
	}
}

public class MusicPlayerDemo {

	public static void main(String[] args) {

		MediaPlayer m = new MusicPlayer();

		m.play();
	}
}