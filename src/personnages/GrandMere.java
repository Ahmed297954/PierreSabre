package personnages;

import java.util.Random;

public class GrandMere extends Humain {

	private Random random = new Random();

	private enum TypeHumain {
		COMMERCANT("commerçant"), RONIN("ronin"), SAMOURAI("samouraï"), YAKUZA("yakuza"), GRANDMERE("grand-mère");

		private String nom;

		TypeHumain(String nom) {
			this.nom = nom;
		}

		@Override
		public String toString() {
			return nom;
		}
	}

	public GrandMere(String nom, int argent) {
		super(nom, "tisane", argent);
	}

	@Override
	protected void memoriser(Humain humain) {
		if (nbConnaissance < 5) {
			super.memoriser(humain);
		} else {
			parler("Oh ma tête ! Je ne peux plus retenir le nom d'une personne supplémentaire !");
		}
	}

	private String humainHasard() {
		TypeHumain[] types = TypeHumain.values();
		int indice = random.nextInt(types.length);
		return types[indice].toString();

	}

	public void ragoter() {
		for (int i = 0; i < nbConnaissance; ++i) {
			Humain connaissance = memoire[i];
			if (connaissance instanceof Traitre) {
				parler("Je sais que " + connaissance.getNom() + " est un traître. Petit chenapan !");
			} else {
				parler("Je crois que " + connaissance.getNom() + " est un " + humainHasard());
			}
		}
	}

}
