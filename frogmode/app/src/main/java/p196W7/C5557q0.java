package p196W7;

/* renamed from: W7.q0 */
/* loaded from: classes3.dex */
public enum C5557q0 extends EnumC5549m1 {
    public C5557q0() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // p196W7.EnumC5549m1
    /* renamed from: d */
    public final void mo9037d(C5501V c5501v, C5511a c5511a) {
        char m9117A = c5511a.m9117A();
        if (m9117A == 0) {
            c5501v.m9112m(this);
            c5511a.m9131b();
            c5501v.m9105f((char) 65533);
            return;
        }
        if (m9117A == '-') {
            c5501v.m9105f(m9117A);
            c5501v.m9100a(EnumC5549m1.f22318P);
            return;
        }
        if (m9117A == '<') {
            c5501v.m9105f(m9117A);
            c5501v.m9100a(EnumC5549m1.f22320R);
            return;
        }
        if (m9117A == 65535) {
            c5501v.m9111l(this);
            c5501v.m9114o(EnumC5549m1.f22341m);
            return;
        }
        char[] cArr = {'-', '<', 0};
        c5511a.m9132c();
        int i8 = c5511a.f22248p;
        int i9 = c5511a.f22249q;
        char[] cArr2 = c5511a.f22247o;
        int i10 = i8;
        loop0: while (i10 < i9) {
            char c6 = cArr2[i10];
            for (int i11 = 0; i11 < 3; i11++) {
                if (c6 == cArr[i11]) {
                    break loop0;
                }
            }
            i10++;
        }
        c5511a.f22248p = i10;
        c5501v.m9107h(i10 > i8 ? C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, i8, i10 - i8) : "");
    }
}
