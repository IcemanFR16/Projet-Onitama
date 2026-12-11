package onitama.modele;

/**
 * Contient les 16 cartes officielles du jeu Onitama,
 * modélisées par des matrices boolean[5][5] centrées en [2][2].
 */
public class CatalogueCartes {

    public static Carte[] creerToutesLesCartes() {
        Carte[] cartes = new Carte[16];

        // 1. TIGRE (Bleu)
        boolean[][] mTigre = new boolean[5][5];
        mTigre[0][2] = true;
        mTigre[3][2] = true;
        cartes[0] = new Carte("Tigre", "Bleu", mTigre);

        // 2. DRAGON (Rouge)
        boolean[][] mDragon = new boolean[5][5];
        mDragon[1][0] = true;
        mDragon[1][4] = true;
        mDragon[3][1] = true;
        mDragon[3][3] = true;
        cartes[1] = new Carte("Dragon", "Rouge", mDragon);

        // 3. GRENOUILLE (Rouge)
        boolean[][] mGrenouille = new boolean[5][5];
        mGrenouille[2][0] = true;
        mGrenouille[1][1] = true;
        mGrenouille[3][3] = true;
        cartes[2] = new Carte("Grenouille", "Rouge", mGrenouille);

        // 4. LAPIN (Bleu)
        boolean[][] mLapin = new boolean[5][5];
        mLapin[3][1] = true;
        mLapin[1][3] = true;
        mLapin[2][4] = true;
        cartes[3] = new Carte("Lapin", "Bleu", mLapin);

        // 5. CRABE (Bleu)
        boolean[][] mCrabe = new boolean[5][5];
        mCrabe[2][0] = true;
        mCrabe[1][2] = true;
        mCrabe[2][4] = true;
        cartes[4] = new Carte("Crabe", "Bleu", mCrabe);

        // 6. ÉLÉPHANT (Rouge)
        boolean[][] mElephant = new boolean[5][5];
        mElephant[1][1] = true;
        mElephant[2][1] = true;
        mElephant[1][3] = true;
        mElephant[2][3] = true;
        cartes[5] = new Carte("Éléphant", "Rouge", mElephant);

        // 7. OIE (Bleu)
        boolean[][] mOie = new boolean[5][5];
        mOie[1][1] = true;
        mOie[2][1] = true;
        mOie[2][3] = true;
        mOie[3][3] = true;
        cartes[6] = new Carte("Oie", "Bleu", mOie);

        // 8. COQ (Rouge)
        boolean[][] mCoq = new boolean[5][5];
        mCoq[3][1] = true;
        mCoq[2][1] = true;
        mCoq[2][3] = true;
        mCoq[1][3] = true;
        cartes[7] = new Carte("Coq", "Rouge", mCoq);

        // 9. SINGE (Bleu)
        boolean[][] mSinge = new boolean[5][5];
        mSinge[1][1] = true;
        mSinge[1][3] = true;
        mSinge[3][1] = true;
        mSinge[3][3] = true;
        cartes[8] = new Carte("Singe", "Bleu", mSinge);

        // 10. MANTE (Rouge)
        boolean[][] mMante = new boolean[5][5];
        mMante[1][1] = true;
        mMante[1][3] = true;
        mMante[3][2] = true;
        cartes[9] = new Carte("Mante", "Rouge", mMante);

        // 11. CHEVAL (Rouge)
        boolean[][] mCheval = new boolean[5][5];
        mCheval[1][2] = true;
        mCheval[2][1] = true;
        mCheval[3][2] = true;
        cartes[10] = new Carte("Cheval", "Rouge", mCheval);

        // 12. BŒUF (Bleu)
        boolean[][] mBoeuf = new boolean[5][5];
        mBoeuf[1][2] = true;
        mBoeuf[2][3] = true;
        mBoeuf[3][2] = true;
        cartes[11] = new Carte("Bœuf", "Bleu", mBoeuf);

        // 13. GRUE (Bleu)
        boolean[][] mGrue = new boolean[5][5];
        mGrue[1][2] = true;
        mGrue[3][1] = true;
        mGrue[3][3] = true;
        cartes[12] = new Carte("Grue", "Bleu", mGrue);

        // 14. SANGLIER (Rouge)
        boolean[][] mSanglier = new boolean[5][5];
        mSanglier[2][1] = true;
        mSanglier[1][2] = true;
        mSanglier[2][3] = true;
        cartes[13] = new Carte("Sanglier", "Rouge", mSanglier);

        // 15. ANGUILLE (Bleu)
        boolean[][] mAnguille = new boolean[5][5];
        mAnguille[1][1] = true;
        mAnguille[3][1] = true;
        mAnguille[2][3] = true;
        cartes[14] = new Carte("Anguille", "Bleu", mAnguille);

        // 16. COBRA (Rouge)
        boolean[][] mCobra = new boolean[5][5];
        mCobra[2][1] = true;
        mCobra[1][3] = true;
        mCobra[3][3] = true;
        cartes[15] = new Carte("Cobra", "Rouge", mCobra);

        return cartes;
    }
}