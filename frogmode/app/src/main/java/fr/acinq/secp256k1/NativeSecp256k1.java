package fr.acinq.secp256k1;

import fr.acinq.secp256k1.Secp256k1;
import p041E6.C0911j;
import p195W6.AbstractC5444k;

/* loaded from: classes.dex */
public final class NativeSecp256k1 implements Secp256k1 {
    public static final NativeSecp256k1 INSTANCE = new NativeSecp256k1();

    private NativeSecp256k1() {
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public void cleanup() {
        Secp256k1CFunctions.secp256k1_context_destroy(Secp256k1Context.getContext());
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] compact2der(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "sig");
        byte[] secp256k1_compact_to_der = Secp256k1CFunctions.secp256k1_compact_to_der(Secp256k1Context.getContext(), bArr);
        AbstractC5444k.m9027g(secp256k1_compact_to_der, "secp256k1_compact_to_der(...)");
        return secp256k1_compact_to_der;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] ecdh(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "privkey");
        AbstractC5444k.m9028h(bArr2, "pubkey");
        byte[] secp256k1_ecdh = Secp256k1CFunctions.secp256k1_ecdh(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_ecdh, "secp256k1_ecdh(...)");
        return secp256k1_ecdh;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] ecdsaRecover(byte[] bArr, byte[] bArr2, int i8) {
        AbstractC5444k.m9028h(bArr, "sig");
        AbstractC5444k.m9028h(bArr2, "message");
        byte[] secp256k1_ecdsa_recover = Secp256k1CFunctions.secp256k1_ecdsa_recover(Secp256k1Context.getContext(), bArr, bArr2, i8);
        AbstractC5444k.m9027g(secp256k1_ecdsa_recover, "secp256k1_ecdsa_recover(...)");
        return secp256k1_ecdsa_recover;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] musigNonceAgg(byte[][] bArr) {
        AbstractC5444k.m9028h(bArr, "pubnonces");
        byte[] secp256k1_musig_nonce_agg = Secp256k1CFunctions.secp256k1_musig_nonce_agg(Secp256k1Context.getContext(), bArr);
        AbstractC5444k.m9027g(secp256k1_musig_nonce_agg, "secp256k1_musig_nonce_agg(...)");
        return secp256k1_musig_nonce_agg;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] musigNonceGen(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        AbstractC5444k.m9028h(bArr, "sessionRandom32");
        AbstractC5444k.m9028h(bArr3, "pubkey");
        byte[] secp256k1_musig_nonce_gen = Secp256k1CFunctions.secp256k1_musig_nonce_gen(Secp256k1Context.getContext(), bArr, bArr2, bArr3, bArr4, bArr5, bArr6);
        AbstractC5444k.m9027g(secp256k1_musig_nonce_gen, "secp256k1_musig_nonce_gen(...)");
        return secp256k1_musig_nonce_gen;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    /* renamed from: musigNonceGenCounter-R4QgNNg, reason: not valid java name */
    public byte[] mo19800musigNonceGenCounterR4QgNNg(long j8, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        AbstractC5444k.m9028h(bArr, "privkey");
        byte[] secp256k1_musig_nonce_gen_counter = Secp256k1CFunctions.secp256k1_musig_nonce_gen_counter(Secp256k1Context.getContext(), j8, bArr, bArr2, bArr3, bArr4);
        AbstractC5444k.m9027g(secp256k1_musig_nonce_gen_counter, "secp256k1_musig_nonce_gen_counter(...)");
        return secp256k1_musig_nonce_gen_counter;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] musigNonceProcess(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        AbstractC5444k.m9028h(bArr, "aggnonce");
        AbstractC5444k.m9028h(bArr2, "msg32");
        AbstractC5444k.m9028h(bArr3, "keyaggCache");
        byte[] secp256k1_musig_nonce_process = Secp256k1CFunctions.secp256k1_musig_nonce_process(Secp256k1Context.getContext(), bArr, bArr2, bArr3);
        AbstractC5444k.m9027g(secp256k1_musig_nonce_process, "secp256k1_musig_nonce_process(...)");
        return secp256k1_musig_nonce_process;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public boolean musigNonceValidate(byte[] bArr, byte[] bArr2) {
        return Secp256k1.DefaultImpls.musigNonceValidate(this, bArr, bArr2);
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] musigPartialSigAgg(byte[] bArr, byte[][] bArr2) {
        AbstractC5444k.m9028h(bArr, "session");
        AbstractC5444k.m9028h(bArr2, "psigs");
        byte[] secp256k1_musig_partial_sig_agg = Secp256k1CFunctions.secp256k1_musig_partial_sig_agg(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_musig_partial_sig_agg, "secp256k1_musig_partial_sig_agg(...)");
        return secp256k1_musig_partial_sig_agg;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public int musigPartialSigVerify(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        AbstractC5444k.m9028h(bArr, "psig");
        AbstractC5444k.m9028h(bArr2, "pubnonce");
        AbstractC5444k.m9028h(bArr3, "pubkey");
        AbstractC5444k.m9028h(bArr4, "keyaggCache");
        AbstractC5444k.m9028h(bArr5, "session");
        return Secp256k1CFunctions.secp256k1_musig_partial_sig_verify(Secp256k1Context.getContext(), bArr, bArr2, bArr3, bArr4, bArr5);
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] musigPartialSign(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        AbstractC5444k.m9028h(bArr, "secnonce");
        AbstractC5444k.m9028h(bArr2, "privkey");
        AbstractC5444k.m9028h(bArr3, "keyaggCache");
        AbstractC5444k.m9028h(bArr4, "session");
        if (!musigNonceValidate(bArr, pubkeyCreate(bArr2))) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        byte[] secp256k1_musig_partial_sign = Secp256k1CFunctions.secp256k1_musig_partial_sign(Secp256k1Context.getContext(), bArr, bArr2, bArr3, bArr4);
        AbstractC5444k.m9027g(secp256k1_musig_partial_sign, "secp256k1_musig_partial_sign(...)");
        return secp256k1_musig_partial_sign;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] musigPubkeyAgg(byte[][] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "pubkeys");
        byte[] secp256k1_musig_pubkey_agg = Secp256k1CFunctions.secp256k1_musig_pubkey_agg(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_musig_pubkey_agg, "secp256k1_musig_pubkey_agg(...)");
        return secp256k1_musig_pubkey_agg;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] musigPubkeyTweakAdd(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "keyaggCache");
        AbstractC5444k.m9028h(bArr2, "tweak32");
        byte[] secp256k1_musig_pubkey_ec_tweak_add = Secp256k1CFunctions.secp256k1_musig_pubkey_ec_tweak_add(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_musig_pubkey_ec_tweak_add, "secp256k1_musig_pubkey_ec_tweak_add(...)");
        return secp256k1_musig_pubkey_ec_tweak_add;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] musigPubkeyXonlyTweakAdd(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "keyaggCache");
        AbstractC5444k.m9028h(bArr2, "tweak32");
        byte[] secp256k1_musig_pubkey_xonly_tweak_add = Secp256k1CFunctions.secp256k1_musig_pubkey_xonly_tweak_add(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_musig_pubkey_xonly_tweak_add, "secp256k1_musig_pubkey_xonly_tweak_add(...)");
        return secp256k1_musig_pubkey_xonly_tweak_add;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] privKeyNegate(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "privkey");
        byte[] secp256k1_ec_seckey_negate = Secp256k1CFunctions.secp256k1_ec_seckey_negate(Secp256k1Context.getContext(), bArr);
        AbstractC5444k.m9027g(secp256k1_ec_seckey_negate, "secp256k1_ec_seckey_negate(...)");
        return secp256k1_ec_seckey_negate;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] privKeyTweakAdd(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "privkey");
        AbstractC5444k.m9028h(bArr2, "tweak");
        byte[] secp256k1_ec_seckey_tweak_add = Secp256k1CFunctions.secp256k1_ec_seckey_tweak_add(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_ec_seckey_tweak_add, "secp256k1_ec_seckey_tweak_add(...)");
        return secp256k1_ec_seckey_tweak_add;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] privKeyTweakMul(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "privkey");
        AbstractC5444k.m9028h(bArr2, "tweak");
        byte[] secp256k1_ec_seckey_tweak_mul = Secp256k1CFunctions.secp256k1_ec_seckey_tweak_mul(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_ec_seckey_tweak_mul, "secp256k1_ec_seckey_tweak_mul(...)");
        return secp256k1_ec_seckey_tweak_mul;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] pubKeyCombine(byte[][] bArr) {
        AbstractC5444k.m9028h(bArr, "pubkeys");
        byte[] secp256k1_ec_pubkey_combine = Secp256k1CFunctions.secp256k1_ec_pubkey_combine(Secp256k1Context.getContext(), bArr);
        AbstractC5444k.m9027g(secp256k1_ec_pubkey_combine, "secp256k1_ec_pubkey_combine(...)");
        return secp256k1_ec_pubkey_combine;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] pubKeyCompress(byte[] bArr) {
        return Secp256k1.DefaultImpls.pubKeyCompress(this, bArr);
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] pubKeyNegate(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "pubkey");
        byte[] secp256k1_ec_pubkey_negate = Secp256k1CFunctions.secp256k1_ec_pubkey_negate(Secp256k1Context.getContext(), bArr);
        AbstractC5444k.m9027g(secp256k1_ec_pubkey_negate, "secp256k1_ec_pubkey_negate(...)");
        return secp256k1_ec_pubkey_negate;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] pubKeyTweakAdd(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "pubkey");
        AbstractC5444k.m9028h(bArr2, "tweak");
        byte[] secp256k1_ec_pubkey_tweak_add = Secp256k1CFunctions.secp256k1_ec_pubkey_tweak_add(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_ec_pubkey_tweak_add, "secp256k1_ec_pubkey_tweak_add(...)");
        return secp256k1_ec_pubkey_tweak_add;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] pubKeyTweakMul(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "pubkey");
        AbstractC5444k.m9028h(bArr2, "tweak");
        byte[] secp256k1_ec_pubkey_tweak_mul = Secp256k1CFunctions.secp256k1_ec_pubkey_tweak_mul(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_ec_pubkey_tweak_mul, "secp256k1_ec_pubkey_tweak_mul(...)");
        return secp256k1_ec_pubkey_tweak_mul;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] pubkeyCreate(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "privkey");
        byte[] secp256k1_ec_pubkey_create = Secp256k1CFunctions.secp256k1_ec_pubkey_create(Secp256k1Context.getContext(), bArr);
        AbstractC5444k.m9027g(secp256k1_ec_pubkey_create, "secp256k1_ec_pubkey_create(...)");
        return secp256k1_ec_pubkey_create;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] pubkeyParse(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "pubkey");
        byte[] secp256k1_ec_pubkey_parse = Secp256k1CFunctions.secp256k1_ec_pubkey_parse(Secp256k1Context.getContext(), bArr);
        AbstractC5444k.m9027g(secp256k1_ec_pubkey_parse, "secp256k1_ec_pubkey_parse(...)");
        return secp256k1_ec_pubkey_parse;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public boolean secKeyVerify(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "privkey");
        return Secp256k1CFunctions.secp256k1_ec_seckey_verify(Secp256k1Context.getContext(), bArr) == 1;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] sign(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "message");
        AbstractC5444k.m9028h(bArr2, "privkey");
        byte[] secp256k1_ecdsa_sign = Secp256k1CFunctions.secp256k1_ecdsa_sign(Secp256k1Context.getContext(), bArr, bArr2);
        AbstractC5444k.m9027g(secp256k1_ecdsa_sign, "secp256k1_ecdsa_sign(...)");
        return secp256k1_ecdsa_sign;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public byte[] signSchnorr(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        AbstractC5444k.m9028h(bArr, "data");
        AbstractC5444k.m9028h(bArr2, "sec");
        byte[] secp256k1_schnorrsig_sign = Secp256k1CFunctions.secp256k1_schnorrsig_sign(Secp256k1Context.getContext(), bArr, bArr2, bArr3);
        AbstractC5444k.m9027g(secp256k1_schnorrsig_sign, "secp256k1_schnorrsig_sign(...)");
        return secp256k1_schnorrsig_sign;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public C0911j signatureNormalize(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "sig");
        byte[] bArr2 = new byte[64];
        return new C0911j(bArr2, Boolean.valueOf(Secp256k1CFunctions.secp256k1_ecdsa_signature_normalize(Secp256k1Context.getContext(), bArr, bArr2) == 1));
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public boolean verify(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        AbstractC5444k.m9028h(bArr, "signature");
        AbstractC5444k.m9028h(bArr2, "message");
        AbstractC5444k.m9028h(bArr3, "pubkey");
        return Secp256k1CFunctions.secp256k1_ecdsa_verify(Secp256k1Context.getContext(), bArr, bArr2, bArr3) == 1;
    }

    @Override // fr.acinq.secp256k1.Secp256k1
    public boolean verifySchnorr(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        AbstractC5444k.m9028h(bArr, "signature");
        AbstractC5444k.m9028h(bArr2, "data");
        AbstractC5444k.m9028h(bArr3, "pub");
        return Secp256k1CFunctions.secp256k1_schnorrsig_verify(Secp256k1Context.getContext(), bArr, bArr2, bArr3) == 1;
    }
}
