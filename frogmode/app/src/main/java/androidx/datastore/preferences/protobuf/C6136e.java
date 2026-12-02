package androidx.datastore.preferences.protobuf;

import p008B.AbstractC0203L;
import p349o.AbstractC10303E;

/* renamed from: androidx.datastore.preferences.protobuf.e */
/* loaded from: classes3.dex */
public final class C6136e extends C6140g {

    /* renamed from: q */
    public final int f24683q;

    /* renamed from: r */
    public final int f24684r;

    public C6136e(byte[] bArr, int i8, int i9) {
        super(bArr);
        C6140g.m10423b(i8, i8 + i9, bArr.length);
        this.f24683q = i8;
        this.f24684r = i9;
    }

    @Override // androidx.datastore.preferences.protobuf.C6140g
    /* renamed from: a */
    public final byte mo10418a(int i8) {
        int i9 = this.f24684r;
        if (((i9 - (i8 + 1)) | i8) >= 0) {
            return this.f24694n[this.f24683q + i8];
        }
        if (i8 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC10303E.m16467u(i8, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "Index > length: ", ", "));
    }

    @Override // androidx.datastore.preferences.protobuf.C6140g
    /* renamed from: j */
    public final void mo10419j(int i8, byte[] bArr) {
        System.arraycopy(this.f24694n, this.f24683q, bArr, 0, i8);
    }

    @Override // androidx.datastore.preferences.protobuf.C6140g
    /* renamed from: k */
    public final int mo10420k() {
        return this.f24683q;
    }

    @Override // androidx.datastore.preferences.protobuf.C6140g
    /* renamed from: l */
    public final byte mo10421l(int i8) {
        return this.f24694n[this.f24683q + i8];
    }

    @Override // androidx.datastore.preferences.protobuf.C6140g
    public final int size() {
        return this.f24684r;
    }
}
