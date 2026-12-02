package p300i5;

/* renamed from: i5.Z */
/* loaded from: classes3.dex */
public final class C8031Z {
    public static final C8022Y Companion = new C8022Y();

    /* renamed from: a */
    public final int f33759a;

    /* renamed from: b */
    public final String f33760b;

    /* renamed from: c */
    public final int f33761c;

    public /* synthetic */ C8031Z(int i8, int i9, int i10, String str) {
        this.f33759a = (i8 & 1) == 0 ? -1 : i9;
        if ((i8 & 2) == 0) {
            this.f33760b = "";
        } else {
            this.f33760b = str;
        }
        if ((i8 & 4) == 0) {
            this.f33761c = 0;
        } else {
            this.f33761c = i10;
        }
    }
}
