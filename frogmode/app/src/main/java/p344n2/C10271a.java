package p344n2;

import android.net.Uri;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p225a2.C5887k;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5884h;

/* renamed from: n2.a */
/* loaded from: classes3.dex */
public final class C10271a implements InterfaceC5884h {

    /* renamed from: m */
    public final InterfaceC5884h f43752m;

    /* renamed from: n */
    public final byte[] f43753n;

    /* renamed from: o */
    public final byte[] f43754o;

    /* renamed from: p */
    public CipherInputStream f43755p;

    public C10271a(InterfaceC5884h interfaceC5884h, byte[] bArr, byte[] bArr2) {
        this.f43752m = interfaceC5884h;
        this.f43753n = bArr;
        this.f43754o = bArr2;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f43752m.mo342D();
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        this.f43755p.getClass();
        int read = this.f43755p.read(bArr, i8, i9);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        if (this.f43755p != null) {
            this.f43755p = null;
            this.f43752m.close();
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        return this.f43752m.mo344r();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        interfaceC5874I.getClass();
        this.f43752m.mo345s(interfaceC5874I);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f43753n, "AES"), new IvParameterSpec(this.f43754o));
                C5887k c5887k = new C5887k(this.f43752m, c5889m);
                this.f43755p = new CipherInputStream(c5887k, cipher);
                c5887k.m9747b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e3) {
                throw new RuntimeException(e3);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e8) {
            throw new RuntimeException(e8);
        }
    }
}
