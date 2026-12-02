package p304j$.time.format;

/* renamed from: j$.time.format.m */
/* loaded from: classes2.dex */
public final class C8448m extends C8449n {
    @Override // p304j$.time.format.C8449n
    /* renamed from: d */
    public final C8449n mo14304d(String str, String str2, C8449n c8449n) {
        return new C8448m(str, str2, c8449n);
    }

    @Override // p304j$.time.format.C8449n
    /* renamed from: b */
    public final boolean mo14303b(char c6, char c8) {
        return C8458w.m14329b(c6, c8);
    }

    @Override // p304j$.time.format.C8449n
    /* renamed from: e */
    public final boolean mo14305e(CharSequence charSequence, int i8, int i9) {
        int length = this.f36226a.length();
        if (length > i9 - i8) {
            return false;
        }
        int i10 = 0;
        while (true) {
            int i11 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i12 = i10 + 1;
            int i13 = i8 + 1;
            if (!C8458w.m14329b(this.f36226a.charAt(i10), charSequence.charAt(i8))) {
                return false;
            }
            i8 = i13;
            length = i11;
            i10 = i12;
        }
    }
}
