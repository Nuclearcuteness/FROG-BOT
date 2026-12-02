package p288h2;

import android.net.Uri;
import com.frogmode.skeleton.ListeningService;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p011B2.C0324h;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p172U1.C4662M;
import p195W6.AbstractC5444k;
import p199X1.InterfaceC5634q;
import p225a2.C5888l;
import p225a2.C5889m;
import p225a2.InterfaceC5870E;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p292h6.InterfaceC7618d;
import p301i6.AbstractC8318Q;
import p320k5.C9301h3;
import p442z0.AbstractC12295c;

/* renamed from: h2.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7546g implements InterfaceC5634q, InterfaceC7618d, InterfaceC5870E {

    /* renamed from: m */
    public final /* synthetic */ int f31051m;

    public /* synthetic */ C7546g(int i8) {
        this.f31051m = i8;
    }

    @Override // p292h6.InterfaceC7618d
    public Object apply(Object obj) {
        return AbstractC8318Q.m13924t(Integer.valueOf(((C0324h) obj).f1059m));
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC7542c interfaceC7542c = (InterfaceC7542c) obj;
        switch (this.f31051m) {
            case 0:
                interfaceC7542c.getClass();
                break;
            case 1:
                interfaceC7542c.getClass();
                break;
            case 2:
                interfaceC7542c.getClass();
                break;
            case 3:
                interfaceC7542c.getClass();
                break;
            case 4:
                interfaceC7542c.getClass();
                break;
            case 5:
                interfaceC7542c.getClass();
                break;
            case 6:
                interfaceC7542c.getClass();
                break;
            case 7:
                interfaceC7542c.getClass();
                break;
            case 8:
                interfaceC7542c.getClass();
                break;
            case 9:
                interfaceC7542c.getClass();
                break;
            case 10:
                interfaceC7542c.getClass();
                break;
            case 11:
                interfaceC7542c.getClass();
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC7542c.getClass();
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                interfaceC7542c.getClass();
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC7542c.getClass();
                break;
            case AbstractC12295c.f51960e /* 15 */:
                interfaceC7542c.getClass();
                break;
            case 16:
                interfaceC7542c.getClass();
                break;
            case 17:
                interfaceC7542c.getClass();
                break;
            case 18:
                interfaceC7542c.getClass();
                break;
            case 19:
                interfaceC7542c.getClass();
                break;
            case 20:
                interfaceC7542c.getClass();
                break;
            case 21:
                interfaceC7542c.getClass();
                break;
            case 22:
                interfaceC7542c.getClass();
                break;
            case 23:
                interfaceC7542c.getClass();
                break;
            case 24:
                interfaceC7542c.getClass();
                break;
            case 25:
                interfaceC7542c.getClass();
                break;
            case 26:
                interfaceC7542c.getClass();
                break;
            default:
                interfaceC7542c.getClass();
                break;
        }
    }

    @Override // p225a2.InterfaceC5870E
    /* renamed from: g */
    public Uri mo187g(Uri uri) {
        return uri;
    }

    @Override // p225a2.InterfaceC5870E
    /* renamed from: i */
    public C5889m mo189i(C5889m c5889m) {
        C9301h3 c9301h3 = ListeningService.f26594y;
        AbstractC5444k.m9028h(c5889m, "data");
        Uri uri = c5889m.f23179a;
        String fragment = uri.getFragment();
        if (fragment == null) {
            fragment = "";
        }
        C0911j c0911j = AbstractC7056w.m12391I0(fragment, "frog-library=", false) ? new C0911j("X-Frog-Library", AbstractC7049p.m12363l1(fragment, "frog-library=")) : fragment.equals("frog-audiozaic") ? new C0911j("Referer", "https://audiozaic.com/") : null;
        if (c0911j == null) {
            return c5889m;
        }
        C5888l m9750a = c5889m.m9750a();
        m9750a.f23170a = uri.buildUpon().fragment(null).build();
        Map map = c5889m.f23183e;
        AbstractC5444k.m9027g(map, "httpRequestHeaders");
        m9750a.f23174e = AbstractC1125G.m2230i0(map, c0911j);
        return m9750a.m9748a();
    }

    public /* synthetic */ C7546g(int i8, long j8, C7540a c7540a) {
        this.f31051m = 0;
    }

    public /* synthetic */ C7546g(int i8, C7540a c7540a) {
        this.f31051m = i8;
    }

    public /* synthetic */ C7546g(int i8, C7540a c7540a, boolean z8) {
        this.f31051m = i8;
    }

    public /* synthetic */ C7546g(C7540a c7540a, float f8) {
        this.f31051m = 27;
    }

    public /* synthetic */ C7546g(C7540a c7540a, int i8, int i9) {
        this.f31051m = i9;
    }

    public /* synthetic */ C7546g(C7540a c7540a, int i8, long j8, long j9) {
        this.f31051m = 19;
    }

    public /* synthetic */ C7546g(C7540a c7540a, long j8, int i8, byte b8) {
        this.f31051m = i8;
    }

    public /* synthetic */ C7546g(C7540a c7540a, C4662M c4662m, int i8) {
        this.f31051m = 26;
    }

    public /* synthetic */ C7546g(C7540a c7540a, Object obj, int i8) {
        this.f31051m = i8;
    }

    public /* synthetic */ C7546g(C7540a c7540a, Object obj, Object obj2, int i8) {
        this.f31051m = i8;
    }
}
