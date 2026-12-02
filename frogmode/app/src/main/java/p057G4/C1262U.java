package p057G4;

import p195W6.AbstractC5444k;

/* renamed from: G4.U */
/* loaded from: classes3.dex */
public final class C1262U {

    /* renamed from: a */
    public final byte[] f4359a;

    /* renamed from: b */
    public final byte[] f4360b;

    public C1262U(byte[] bArr, byte[] bArr2, int i8) {
        switch (i8) {
            case 1:
                AbstractC5444k.m9028h(bArr, "iv");
                AbstractC5444k.m9028h(bArr2, "ciphertext");
                this.f4359a = bArr;
                this.f4360b = bArr2;
                break;
            default:
                AbstractC5444k.m9028h(bArr2, "publicKey");
                this.f4359a = bArr;
                this.f4360b = bArr2;
                break;
        }
    }
}
