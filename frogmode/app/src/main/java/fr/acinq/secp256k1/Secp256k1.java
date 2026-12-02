package fr.acinq.secp256k1;

import java.util.Arrays;
import java.util.NoSuchElementException;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;

/* loaded from: classes.dex */
public interface Secp256k1 {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int MUSIG2_PUBLIC_KEYAGG_CACHE_SIZE = 197;
    public static final int MUSIG2_PUBLIC_NONCE_SIZE = 66;
    public static final int MUSIG2_PUBLIC_SESSION_SIZE = 133;
    public static final int MUSIG2_SECRET_NONCE_SIZE = 132;

    public static final class Companion implements Secp256k1 {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MUSIG2_PUBLIC_KEYAGG_CACHE_SIZE = 197;
        public static final int MUSIG2_PUBLIC_NONCE_SIZE = 66;
        public static final int MUSIG2_PUBLIC_SESSION_SIZE = 133;
        public static final int MUSIG2_SECRET_NONCE_SIZE = 132;
        private final /* synthetic */ Secp256k1 $$delegate_0 = Secp256k1JvmKt.getSecpk256k1();

        private Companion() {
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public void cleanup() {
            this.$$delegate_0.cleanup();
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] compact2der(byte[] bArr) {
            AbstractC5444k.m9028h(bArr, "sig");
            return this.$$delegate_0.compact2der(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] ecdh(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "privkey");
            AbstractC5444k.m9028h(bArr2, "pubkey");
            return this.$$delegate_0.ecdh(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] ecdsaRecover(byte[] bArr, byte[] bArr2, int i8) {
            AbstractC5444k.m9028h(bArr, "sig");
            AbstractC5444k.m9028h(bArr2, "message");
            return this.$$delegate_0.ecdsaRecover(bArr, bArr2, i8);
        }

        public final Secp256k1 get() {
            return this;
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] musigNonceAgg(byte[][] bArr) {
            AbstractC5444k.m9028h(bArr, "pubnonces");
            return this.$$delegate_0.musigNonceAgg(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] musigNonceGen(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
            AbstractC5444k.m9028h(bArr, "sessionRandom32");
            AbstractC5444k.m9028h(bArr3, "pubkey");
            return this.$$delegate_0.musigNonceGen(bArr, bArr2, bArr3, bArr4, bArr5, bArr6);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        /* renamed from: musigNonceGenCounter-R4QgNNg */
        public byte[] mo19800musigNonceGenCounterR4QgNNg(long j8, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
            AbstractC5444k.m9028h(bArr, "privkey");
            return this.$$delegate_0.mo19800musigNonceGenCounterR4QgNNg(j8, bArr, bArr2, bArr3, bArr4);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] musigNonceProcess(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            AbstractC5444k.m9028h(bArr, "aggnonce");
            AbstractC5444k.m9028h(bArr2, "msg32");
            AbstractC5444k.m9028h(bArr3, "keyaggCache");
            return this.$$delegate_0.musigNonceProcess(bArr, bArr2, bArr3);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public boolean musigNonceValidate(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "secretnonce");
            AbstractC5444k.m9028h(bArr2, "pubkey");
            return this.$$delegate_0.musigNonceValidate(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] musigPartialSigAgg(byte[] bArr, byte[][] bArr2) {
            AbstractC5444k.m9028h(bArr, "session");
            AbstractC5444k.m9028h(bArr2, "psigs");
            return this.$$delegate_0.musigPartialSigAgg(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public int musigPartialSigVerify(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
            AbstractC5444k.m9028h(bArr, "psig");
            AbstractC5444k.m9028h(bArr2, "pubnonce");
            AbstractC5444k.m9028h(bArr3, "pubkey");
            AbstractC5444k.m9028h(bArr4, "keyaggCache");
            AbstractC5444k.m9028h(bArr5, "session");
            return this.$$delegate_0.musigPartialSigVerify(bArr, bArr2, bArr3, bArr4, bArr5);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] musigPartialSign(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
            AbstractC5444k.m9028h(bArr, "secnonce");
            AbstractC5444k.m9028h(bArr2, "privkey");
            AbstractC5444k.m9028h(bArr3, "keyaggCache");
            AbstractC5444k.m9028h(bArr4, "session");
            return this.$$delegate_0.musigPartialSign(bArr, bArr2, bArr3, bArr4);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] musigPubkeyAgg(byte[][] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "pubkeys");
            return this.$$delegate_0.musigPubkeyAgg(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] musigPubkeyTweakAdd(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "keyaggCache");
            AbstractC5444k.m9028h(bArr2, "tweak32");
            return this.$$delegate_0.musigPubkeyTweakAdd(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] musigPubkeyXonlyTweakAdd(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "keyaggCache");
            AbstractC5444k.m9028h(bArr2, "tweak32");
            return this.$$delegate_0.musigPubkeyXonlyTweakAdd(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] privKeyNegate(byte[] bArr) {
            AbstractC5444k.m9028h(bArr, "privkey");
            return this.$$delegate_0.privKeyNegate(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] privKeyTweakAdd(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "privkey");
            AbstractC5444k.m9028h(bArr2, "tweak");
            return this.$$delegate_0.privKeyTweakAdd(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] privKeyTweakMul(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "privkey");
            AbstractC5444k.m9028h(bArr2, "tweak");
            return this.$$delegate_0.privKeyTweakMul(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] pubKeyCombine(byte[][] bArr) {
            AbstractC5444k.m9028h(bArr, "pubkeys");
            return this.$$delegate_0.pubKeyCombine(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] pubKeyCompress(byte[] bArr) {
            AbstractC5444k.m9028h(bArr, "pubkey");
            return this.$$delegate_0.pubKeyCompress(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] pubKeyNegate(byte[] bArr) {
            AbstractC5444k.m9028h(bArr, "pubkey");
            return this.$$delegate_0.pubKeyNegate(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] pubKeyTweakAdd(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "pubkey");
            AbstractC5444k.m9028h(bArr2, "tweak");
            return this.$$delegate_0.pubKeyTweakAdd(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] pubKeyTweakMul(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "pubkey");
            AbstractC5444k.m9028h(bArr2, "tweak");
            return this.$$delegate_0.pubKeyTweakMul(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] pubkeyCreate(byte[] bArr) {
            AbstractC5444k.m9028h(bArr, "privkey");
            return this.$$delegate_0.pubkeyCreate(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] pubkeyParse(byte[] bArr) {
            AbstractC5444k.m9028h(bArr, "pubkey");
            return this.$$delegate_0.pubkeyParse(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public boolean secKeyVerify(byte[] bArr) {
            AbstractC5444k.m9028h(bArr, "privkey");
            return this.$$delegate_0.secKeyVerify(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] sign(byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "message");
            AbstractC5444k.m9028h(bArr2, "privkey");
            return this.$$delegate_0.sign(bArr, bArr2);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public byte[] signSchnorr(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            AbstractC5444k.m9028h(bArr, "data");
            AbstractC5444k.m9028h(bArr2, "sec");
            return this.$$delegate_0.signSchnorr(bArr, bArr2, bArr3);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public C0911j signatureNormalize(byte[] bArr) {
            AbstractC5444k.m9028h(bArr, "sig");
            return this.$$delegate_0.signatureNormalize(bArr);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public boolean verify(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            AbstractC5444k.m9028h(bArr, "signature");
            AbstractC5444k.m9028h(bArr2, "message");
            AbstractC5444k.m9028h(bArr3, "pubkey");
            return this.$$delegate_0.verify(bArr, bArr2, bArr3);
        }

        @Override // fr.acinq.secp256k1.Secp256k1
        public boolean verifySchnorr(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            AbstractC5444k.m9028h(bArr, "signature");
            AbstractC5444k.m9028h(bArr2, "data");
            AbstractC5444k.m9028h(bArr3, "pub");
            return this.$$delegate_0.verifySchnorr(bArr, bArr2, bArr3);
        }
    }

    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static boolean musigNonceValidate(Secp256k1 secp256k1, byte[] bArr, byte[] bArr2) {
            AbstractC5444k.m9028h(bArr, "secretnonce");
            AbstractC5444k.m9028h(bArr2, "pubkey");
            if (bArr.length != 132) {
                return false;
            }
            if (bArr2.length != 33 && bArr2.length != 65) {
                return false;
            }
            byte[] pubkeyParse = Secp256k1.Companion.pubkeyParse(bArr2);
            byte[] m2271e0 = AbstractC1145n.m2271e0(bArr, 68, 100);
            AbstractC1145n.m2283q0(m2271e0);
            byte[] m2271e02 = AbstractC1145n.m2271e0(bArr, 100, 132);
            AbstractC1145n.m2283q0(m2271e02);
            return Arrays.equals(m2271e0, AbstractC1145n.m2271e0(pubkeyParse, 1, 33)) && Arrays.equals(m2271e02, AbstractC1145n.m2271e0(pubkeyParse, 33, 65));
        }

        public static byte[] pubKeyCompress(Secp256k1 secp256k1, byte[] bArr) {
            byte b8;
            AbstractC5444k.m9028h(bArr, "pubkey");
            if (bArr.length == 33 && ((b8 = bArr[0]) == 2 || b8 == 3)) {
                return bArr;
            }
            if (bArr.length != 65 || bArr[0] != 4) {
                throw new Secp256k1Exception("invalid public key");
            }
            byte[] copyOf = Arrays.copyOf(bArr, 33);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            if (bArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            copyOf[0] = bArr[bArr.length + (-1)] % 2 == 0 ? (byte) 2 : (byte) 3;
            return copyOf;
        }
    }

    void cleanup();

    byte[] compact2der(byte[] bArr);

    byte[] ecdh(byte[] bArr, byte[] bArr2);

    byte[] ecdsaRecover(byte[] bArr, byte[] bArr2, int i8);

    byte[] musigNonceAgg(byte[][] bArr);

    byte[] musigNonceGen(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6);

    /* renamed from: musigNonceGenCounter-R4QgNNg */
    byte[] mo19800musigNonceGenCounterR4QgNNg(long j8, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    byte[] musigNonceProcess(byte[] bArr, byte[] bArr2, byte[] bArr3);

    boolean musigNonceValidate(byte[] bArr, byte[] bArr2);

    byte[] musigPartialSigAgg(byte[] bArr, byte[][] bArr2);

    int musigPartialSigVerify(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);

    byte[] musigPartialSign(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    byte[] musigPubkeyAgg(byte[][] bArr, byte[] bArr2);

    byte[] musigPubkeyTweakAdd(byte[] bArr, byte[] bArr2);

    byte[] musigPubkeyXonlyTweakAdd(byte[] bArr, byte[] bArr2);

    byte[] privKeyNegate(byte[] bArr);

    byte[] privKeyTweakAdd(byte[] bArr, byte[] bArr2);

    byte[] privKeyTweakMul(byte[] bArr, byte[] bArr2);

    byte[] pubKeyCombine(byte[][] bArr);

    byte[] pubKeyCompress(byte[] bArr);

    byte[] pubKeyNegate(byte[] bArr);

    byte[] pubKeyTweakAdd(byte[] bArr, byte[] bArr2);

    byte[] pubKeyTweakMul(byte[] bArr, byte[] bArr2);

    byte[] pubkeyCreate(byte[] bArr);

    byte[] pubkeyParse(byte[] bArr);

    boolean secKeyVerify(byte[] bArr);

    byte[] sign(byte[] bArr, byte[] bArr2);

    byte[] signSchnorr(byte[] bArr, byte[] bArr2, byte[] bArr3);

    C0911j signatureNormalize(byte[] bArr);

    boolean verify(byte[] bArr, byte[] bArr2, byte[] bArr3);

    boolean verifySchnorr(byte[] bArr, byte[] bArr2, byte[] bArr3);
}
