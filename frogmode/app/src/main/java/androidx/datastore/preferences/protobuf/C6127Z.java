package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.Z */
/* loaded from: classes.dex */
public final class C6127Z {

    /* renamed from: a */
    public final AbstractC6174x f24664a;

    /* renamed from: b */
    public final String f24665b;

    /* renamed from: c */
    public final Object[] f24666c;

    /* renamed from: d */
    public final int f24667d;

    public C6127Z(AbstractC6174x abstractC6174x, String str, Object[] objArr) {
        this.f24664a = abstractC6174x;
        this.f24665b = str;
        this.f24666c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f24667d = charAt;
            return;
        }
        int i8 = charAt & 8191;
        int i9 = 1;
        int i10 = 13;
        while (true) {
            int i11 = i9 + 1;
            char charAt2 = str.charAt(i9);
            if (charAt2 < 55296) {
                this.f24667d = i8 | (charAt2 << i10);
                return;
            } else {
                i8 |= (charAt2 & 8191) << i10;
                i10 += 13;
                i9 = i11;
            }
        }
    }

    /* renamed from: a */
    public final int m10376a() {
        int i8 = this.f24667d;
        if ((i8 & 1) != 0) {
            return 1;
        }
        return (i8 & 4) == 4 ? 3 : 2;
    }
}
