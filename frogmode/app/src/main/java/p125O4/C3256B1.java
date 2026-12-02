package p125O4;

import com.google.android.gms.cast.MediaError;
import p040E5.C0890r;
import p049F5.C1096d;
import p058G5.AbstractC1304g;
import p058G5.C1305h;
import p109M4.C3057n0;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;

/* renamed from: O4.B1 */
/* loaded from: classes3.dex */
public final class C3256B1 extends AbstractC1304g {

    /* renamed from: m */
    public String f11756m;

    /* renamed from: n */
    public final /* synthetic */ C3260C1 f11757n;

    public C3256B1(C3260C1 c3260c1) {
        this.f11757n = c3260c1;
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: c */
    public final void mo2751c(MediaError mediaError) {
        C3057n0 c3057n0 = C3057n0.f11008a;
        Object obj = mediaError.f26640o;
        if (obj == null) {
            obj = "none";
        }
        String str = mediaError.f26638m;
        if (str == null) {
            str = "none";
        }
        String str2 = mediaError.f26641p;
        String str3 = str2 != null ? str2 : "none";
        StringBuilder sb = new StringBuilder("Cast receiver media error detailedCode=");
        sb.append(obj);
        sb.append(" type=");
        sb.append(str);
        sb.append(" reason=");
        AbstractC10303E.m16442F(sb, str3, c3057n0);
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: j */
    public final void mo2183j() {
        C1305h m5800c;
        C0890r m2757d;
        C1096d m2217c = this.f11757n.f11766b.m2217c();
        if (m2217c == null || (m5800c = AbstractC3265D2.m5800c(m2217c)) == null || (m2757d = m5800c.m2757d()) == null) {
            return;
        }
        int i8 = m2757d.f3212q;
        String m16467u = i8 != 0 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? i8 != 5 ? AbstractC10303E.m16467u(i8, "state") : "LOADING" : "BUFFERING" : "PAUSED" : "PLAYING" : "IDLE" : "UNKNOWN";
        int i9 = m2757d.f3213r;
        String m8444o = AbstractC5147m.m8444o("state=", m16467u, " idleReason=", i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? AbstractC10303E.m16467u(i9, "reason") : "error" : "interrupted" : "canceled" : "finished" : "none");
        if (AbstractC5444k.m9023c(m8444o, this.f11756m)) {
            return;
        }
        this.f11756m = m8444o;
        AbstractC10980c.m17938t("Cast receiver ", m8444o, C3057n0.f11008a);
    }
}
