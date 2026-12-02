package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p050F6.C1157z;
import p070I0.C1554K;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6496e;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p266e7.C7047n;
import p333m0.AbstractC10102f;

/* renamed from: K4.ya */
/* loaded from: classes3.dex */
public final class C2696ya extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public Object f9634q;

    /* renamed from: r */
    public String f9635r;

    /* renamed from: s */
    public int f9636s;

    /* renamed from: t */
    public final /* synthetic */ C6496e f9637t;

    /* renamed from: u */
    public final /* synthetic */ Media f9638u;

    /* renamed from: v */
    public final /* synthetic */ int f9639v;

    /* renamed from: w */
    public final /* synthetic */ String f9640w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2696ya(C6496e c6496e, Media media, int i8, String str, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f9637t = c6496e;
        this.f9638u = media;
        this.f9639v = i8;
        this.f9640w = str;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = this.f9639v;
        String str = this.f9640w;
        return new C2696ya(this.f9637t, this.f9638u, i8, str, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0152, code lost:
    
        if (r0 == r7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0154, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x007a, code lost:
    
        if (r1 == r7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0064, code lost:
    
        if (r11 == r7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0056, code lost:
    
        if (r1 == r7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x019d, code lost:
    
        if (r0.equals("jpn") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01bb, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b8, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1(r0) != false) goto L94;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m11331l;
        String str;
        Object m11330k;
        Object m11340p;
        C2584qa c2584qa;
        String str2;
        String str3;
        Object m4769g;
        String str4;
        String str5;
        Object m7903z;
        int i8 = 3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f9636s;
        int i10 = this.f9639v;
        C6496e c6496e = this.f9637t;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f9636s = 1;
            m11331l = C6496e.m11331l(c6496e, this.f9638u, this);
        } else if (i9 == 1) {
            AbstractC4759u.m7881Y(obj);
            m11331l = obj;
        } else if (i9 == 2) {
            str = (String) this.f9634q;
            AbstractC4759u.m7881Y(obj);
            m11330k = obj;
            String str6 = (String) m11330k;
            if (str6 == null) {
                throw new IllegalStateException(("AnimePahe has no episode " + i10).toString());
            }
            String m8444o = AbstractC5147m.m8444o("/play/", str, "/", str6);
            this.f9634q = null;
            this.f9636s = 3;
            m11340p = c6496e.m11340p(m8444o, this);
        } else {
            if (i9 != 3) {
                if (i9 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str7 = this.f9635r;
                C2584qa c2584qa2 = (C2584qa) this.f9634q;
                AbstractC4759u.m7881Y(obj);
                c2584qa = c2584qa2;
                str3 = str7;
                m4769g = obj;
                String str8 = (String) m4769g;
                if (str8 == null) {
                    throw new IllegalStateException("Kwik embed did not load");
                }
                C2626ta c2626ta = C2626ta.f9430a;
                String m4224b = AbstractC2049E.m4223a(str8) ? AbstractC2049E.m4224b(str8) : null;
                if (m4224b != null) {
                    str8 = m4224b;
                }
                C7045l m12323b = C2626ta.f9432c.m12323b(str8, 0);
                String m12319c = m12323b != null ? m12323b.m12319c() : null;
                if (m12319c == null) {
                    throw new IllegalStateException("Kwik embed carried no playlist");
                }
                if (c2584qa != null) {
                    String str9 = c2584qa.f9301d;
                    c6496e.getClass();
                    switch (str9.hashCode()) {
                        case 98468:
                            if (str9.equals("chi")) {
                                str9 = "Chinese";
                                break;
                            }
                            break;
                        case 100574:
                            if (str9.equals("eng")) {
                                str9 = "English";
                                break;
                            }
                            break;
                        case 105448:
                            break;
                        case 106382:
                            if (str9.equals("kor")) {
                                str9 = "Korean";
                                break;
                            }
                            break;
                    }
                    str4 = str9;
                } else {
                    str4 = null;
                }
                if (c2584qa != null) {
                    StringBuilder sb = new StringBuilder();
                    String str10 = c2584qa.f9299b;
                    if (AbstractC7049p.m12354c1(str10)) {
                        str10 = "Kwik";
                    }
                    sb.append(str10);
                    Integer num = c2584qa.f9300c;
                    if (num != null) {
                        sb.append(" " + num.intValue() + "p");
                    }
                    if (c2584qa.f9302e) {
                        sb.append(" AV1");
                    }
                    str5 = sb.toString();
                } else {
                    str5 = null;
                }
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str5, str4}), " ", null, null, 0, null, null, 62);
                String str11 = AbstractC7049p.m12354c1(m2306R0) ? "Kwik" : m2306R0;
                c6496e.getClass();
                try {
                    URI uri = new URI(str3);
                    m7903z = uri.getScheme() + "://" + uri.getAuthority() + "/";
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                String str12 = (String) m7903z;
                if (str12 == null) {
                    str12 = "https://kwik.cx/";
                }
                return new SourcesResult(AbstractC4759u.m7871M(new StreamItem(m12319c, "hls", str11, str4, str12, true, null, c2584qa != null ? c2584qa.f9300c : null, null, null, false, 0L, null, null, 16128, null)), C1157z.f3959m, null, null, 0L, 16, null);
            }
            AbstractC4759u.m7881Y(obj);
            m11340p = obj;
            String str13 = (String) m11340p;
            C2626ta c2626ta2 = C2626ta.f9430a;
            AbstractC5444k.m9028h(str13, "playHtml");
            List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(C2626ta.f9437h, str13), new C2171M9(i8)));
            boolean z8 = AbstractC10102f.f43275g;
            String str14 = this.f9640w;
            AbstractC5444k.m9028h(str14, "audio");
            boolean equalsIgnoreCase = str14.equalsIgnoreCase("dub");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : m12199B0) {
                if ((!((C2584qa) obj2).f9301d.equals("jpn")) == equalsIgnoreCase) {
                    arrayList.add(obj2);
                }
            }
            c2584qa = (C2584qa) AbstractC1147p.m2312X0(arrayList, new C1554K(12, new C2612sa(new C2598ra(0, equalsIgnoreCase), z8)));
            if (c2584qa == null && str14.equals("dub")) {
                throw new IllegalStateException(("AnimePahe has no dub for episode " + i10).toString());
            }
            if (c2584qa != null) {
                str2 = c2584qa.f9298a;
            } else {
                C7045l m12323b2 = C2626ta.f9431b.m12323b(str13, 0);
                if (m12323b2 == null || (str2 = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null || !AbstractC7049p.m12340O0(str2, "kwik", true)) {
                    str2 = null;
                }
                if (str2 == null) {
                    throw new IllegalStateException("AnimePahe play page named no embed");
                }
            }
            str3 = str2;
            C2542na c2542na = C2542na.f9166a;
            this.f9634q = c2584qa;
            this.f9635r = str3;
            this.f9636s = 4;
            m4769g = c2542na.m4769g(str3, "https://animepahe.pw/", AbstractC10102f.f43275g ? 8000L : 15000L, this);
        }
        str = (String) m11331l;
        this.f9634q = str;
        this.f9636s = 2;
        m11330k = C6496e.m11330k(c6496e, str, i10, this);
    }
}
