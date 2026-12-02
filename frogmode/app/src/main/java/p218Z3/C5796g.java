package p218Z3;

import android.os.Build;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p210Y3.C5751h;
import p227a4.AbstractC5914g;
import p247c4.C6510s;

/* renamed from: Z3.g */
/* loaded from: classes.dex */
public final class C5796g extends AbstractC5792c {

    /* renamed from: c */
    public static final String f22914c;

    /* renamed from: b */
    public final int f22915b;

    static {
        String m7576g = C4521v.m7576g("NetworkNotRoamingCtrlr");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f22914c = m7576g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5796g(AbstractC5914g abstractC5914g) {
        super(abstractC5914g);
        AbstractC5444k.m9028h(abstractC5914g, "tracker");
        this.f22915b = 7;
    }

    @Override // p218Z3.InterfaceC5794e
    /* renamed from: a */
    public final boolean mo9549a(C6510s c6510s) {
        AbstractC5444k.m9028h(c6510s, "workSpec");
        return c6510s.f26283j.f17436a == 4;
    }

    @Override // p218Z3.AbstractC5792c
    /* renamed from: d */
    public final int mo9613d() {
        return this.f22915b;
    }

    @Override // p218Z3.AbstractC5792c
    /* renamed from: e */
    public final boolean mo9614e(Object obj) {
        C5751h c5751h = (C5751h) obj;
        AbstractC5444k.m9028h(c5751h, "value");
        int i8 = Build.VERSION.SDK_INT;
        boolean z8 = c5751h.f22767a;
        if (i8 >= 24) {
            return (z8 && c5751h.f22770d) ? false : true;
        }
        C4521v.m7575e().m7577a(f22914c, "Not-roaming network constraint is not supported before API 24, only checking for connected state.");
        return !z8;
    }
}
