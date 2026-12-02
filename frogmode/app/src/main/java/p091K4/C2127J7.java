package p091K4;

import kotlinx.serialization.KSerializer;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p333m0.AbstractC10108l;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.J7 */
/* loaded from: classes3.dex */
public final class C2127J7 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f7707q;

    /* renamed from: r */
    public final /* synthetic */ int f7708r;

    /* renamed from: s */
    public final /* synthetic */ C2211P7 f7709s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2127J7(int i8, C2211P7 c2211p7, InterfaceC2717d interfaceC2717d, int i9) {
        super(1, interfaceC2717d);
        this.f7707q = i9;
        this.f7708r = i8;
        this.f7709s = c2211p7;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f7707q) {
            case 0:
                return new C2127J7(this.f7708r, this.f7709s, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            default:
                return new C2127J7(this.f7708r, this.f7709s, interfaceC2717d, 1).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str = "";
        C2414e8 c2414e8 = null;
        C2498k8 c2498k8 = null;
        C2211P7 c2211p7 = this.f7709s;
        int i8 = this.f7708r;
        switch (this.f7707q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                String m510k = AbstractC0203L.m510k(i8 / 1000, i8, "https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/anime/", "/", "/lili.json");
                C12472F c12472f = new C12472F();
                c12472f.m19719i(m510k);
                c12472f.m19715e("Accept", "application/json");
                C12476J m2010f = c2211p7.f8037a.m19710b(c12472f.m19712b()).m2010f();
                int i9 = m2010f.f52603p;
                if (i9 != 404) {
                    try {
                        if (!m2010f.m19739e()) {
                            throw new IllegalStateException(("Konoha HTTP " + i9).toString());
                        }
                        C11862s c11862s = c2211p7.f8038b;
                        KSerializer m16126e0 = AbstractC10108l.m16126e0(C2414e8.Companion.serializer());
                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                        if (m19744m != null) {
                            str = m19744m;
                        }
                        c2414e8 = (C2414e8) c11862s.m19038b(str, m16126e0);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                m2010f.close();
                return c2414e8;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C12472F c12472f2 = new C12472F();
                c12472f2.m19719i(AbstractC0203L.m510k(i8 / 1000, i8, "https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/skip/", "/", ".json"));
                c12472f2.m19715e("Accept", "application/json");
                C12476J m2010f2 = c2211p7.f8037a.m19710b(c12472f2.m19712b()).m2010f();
                int i10 = m2010f2.f52603p;
                if (i10 != 404) {
                    try {
                        if (!m2010f2.m19739e()) {
                            throw new IllegalStateException(("Konoha skip HTTP " + i10).toString());
                        }
                        C11862s c11862s2 = c2211p7.f8038b;
                        KSerializer serializer = C2498k8.Companion.serializer();
                        AbstractC12477K abstractC12477K2 = m2010f2.f52606s;
                        String m19744m2 = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                        if (m19744m2 != null) {
                            str = m19744m2;
                        }
                        c2498k8 = (C2498k8) c11862s2.m19038b(str, serializer);
                    } finally {
                    }
                }
                m2010f2.close();
                return c2498k8;
        }
    }
}
