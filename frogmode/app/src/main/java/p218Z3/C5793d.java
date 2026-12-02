package p218Z3;

import android.os.Build;
import p195W6.AbstractC5444k;
import p210Y3.C5751h;
import p227a4.AbstractC5914g;
import p227a4.C5908a;
import p247c4.C6510s;

/* renamed from: Z3.d */
/* loaded from: classes.dex */
public final class C5793d extends AbstractC5792c {

    /* renamed from: b */
    public final /* synthetic */ int f22910b;

    /* renamed from: c */
    public final int f22911c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5793d(AbstractC5914g abstractC5914g, int i8) {
        super(abstractC5914g);
        this.f22910b = i8;
        switch (i8) {
            case 2:
                AbstractC5444k.m9028h(abstractC5914g, "tracker");
                super(abstractC5914g);
                this.f22911c = 7;
                break;
            case 3:
                AbstractC5444k.m9028h(abstractC5914g, "tracker");
                super(abstractC5914g);
                this.f22911c = 7;
                break;
            case 4:
                AbstractC5444k.m9028h(abstractC5914g, "tracker");
                super(abstractC5914g);
                this.f22911c = 9;
                break;
            default:
                AbstractC5444k.m9028h(abstractC5914g, "tracker");
                this.f22911c = 6;
                break;
        }
    }

    @Override // p218Z3.InterfaceC5794e
    /* renamed from: a */
    public final boolean mo9549a(C6510s c6510s) {
        switch (this.f22910b) {
            case 0:
                AbstractC5444k.m9028h(c6510s, "workSpec");
                return c6510s.f26283j.f17438c;
            case 1:
                AbstractC5444k.m9028h(c6510s, "workSpec");
                return c6510s.f26283j.f17440e;
            case 2:
                AbstractC5444k.m9028h(c6510s, "workSpec");
                return c6510s.f26283j.f17436a == 2;
            case 3:
                AbstractC5444k.m9028h(c6510s, "workSpec");
                int i8 = c6510s.f26283j.f17436a;
                return i8 == 3 || (Build.VERSION.SDK_INT >= 30 && i8 == 6);
            default:
                AbstractC5444k.m9028h(c6510s, "workSpec");
                return c6510s.f26283j.f17441f;
        }
    }

    @Override // p218Z3.AbstractC5792c
    /* renamed from: d */
    public final int mo9613d() {
        switch (this.f22910b) {
        }
        return this.f22911c;
    }

    @Override // p218Z3.AbstractC5792c
    /* renamed from: e */
    public final boolean mo9614e(Object obj) {
        switch (this.f22910b) {
            case 2:
                C5751h c5751h = (C5751h) obj;
                AbstractC5444k.m9028h(c5751h, "value");
                int i8 = Build.VERSION.SDK_INT;
                boolean z8 = c5751h.f22767a;
                if (i8 < 26 ? z8 : z8 && c5751h.f22768b) {
                }
            case 3:
                C5751h c5751h2 = (C5751h) obj;
                AbstractC5444k.m9028h(c5751h2, "value");
                if (!c5751h2.f22767a || c5751h2.f22769c) {
                }
                break;
        }
        return !((Boolean) obj).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5793d(C5908a c5908a) {
        super(c5908a);
        this.f22910b = 1;
        AbstractC5444k.m9028h(c5908a, "tracker");
        this.f22911c = 5;
    }
}
