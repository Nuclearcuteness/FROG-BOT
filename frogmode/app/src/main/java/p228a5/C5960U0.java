package p228a5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: a5.U0 */
/* loaded from: classes3.dex */
public final class C5960U0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23596m;

    /* renamed from: n */
    public final /* synthetic */ C5971a f23597n;

    public /* synthetic */ C5960U0(C5971a c5971a, int i8) {
        this.f23596m = i8;
        this.f23597n = c5971a;
    }

    /* JADX WARN: Type inference failed for: r5v23, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f23596m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC5988i.m9876t(this.f23597n.f23678e, c5155q, 0);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC5988i.m9871o("Formats", "What your list is made of", this.f23597n.f23681h, c5155q2, 54);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC5988i.m9871o("Top studios", "Who made what you have started", this.f23597n.f23682i, c5155q3, 54);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC5988i.m9865i("Release years", "When the titles on your list came out", this.f23597n.f23683j, c5155q4, 54);
                }
                break;
            default:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC5988i.m9865i("Your scores", "How you rate what you have scored", this.f23597n.f23684k, c5155q5, 54);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
