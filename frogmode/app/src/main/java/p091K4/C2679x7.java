package p091K4;

import android.content.Context;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.Media;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Set;
import p017C.InterfaceC0425y;
import p026D.C0506n;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.C1012Z;
import p050F6.C1157z;
import p082J4.AbstractC1913g;
import p082J4.AbstractC1922p;
import p082J4.C1907a;
import p100L4.C2880c2;
import p109M4.C3057n0;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p125O4.C3374e0;
import p129P.AbstractC3487a;
import p141Q4.C3693q;
import p166T3.C4503d;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p293h7.C7703r;
import p310j4.C8936f;
import p342n0.EnumC10262u;
import p349o.AbstractC10303E;
import p398t7.C11137a;
import p414v7.C11571O;
import p423w7.AbstractC11858o;

/* renamed from: K4.x7 */
/* loaded from: classes.dex */
public final /* synthetic */ class C2679x7 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f9587m;

    /* renamed from: n */
    public final /* synthetic */ Object f9588n;

    public /* synthetic */ C2679x7(int i8, Object obj) {
        this.f9587m = i8;
        this.f9588n = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0911j c0911j;
        C2166M4 c2166m4;
        int i8 = 1;
        switch (this.f9587m) {
            case 0:
                InputStream inputStream = (InputStream) obj;
                AbstractC5444k.m9028h(inputStream, "stream");
                return AbstractC11858o.m19053j(((C2211P7) this.f9588n).f8038b.m19040d(AbstractC3487a.m6318Y(new BufferedReader(new InputStreamReader(inputStream, AbstractC7034a.f28352a), 8192))));
            case 1:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "it");
                Double d8 = (Double) this.f9588n;
                return Boolean.valueOf(d8 == null || episodeItem.getNumber() >= d8.doubleValue());
            case 2:
                C3374e0 c3374e0 = (C3374e0) obj;
                AbstractC5444k.m9028h(c3374e0, "it");
                if (c3374e0.m6065j()) {
                    if (((Set) this.f9588n).contains(c3374e0.m6058c())) {
                        r1 = true;
                    }
                }
                return Boolean.valueOf(r1);
            case 3:
                C2461i c2461i = (C2461i) this.f9588n;
                C2531n c2531n = (C2531n) obj;
                AbstractC5444k.m9028h(c2531n, "it");
                C2503l c2503l = C2503l.f9042a;
                long j8 = c2461i.f8916a;
                C2475j c2475j = C2503l.f9047f;
                if (c2475j != null && c2475j.m4691a().f8916a == j8 && !AbstractC7049p.m12354c1(c2531n.m4754b()) && C2503l.f9048g.contains(c2531n.m4753a())) {
                    C3057n0.f11008a.m5415e("AllAnime CAPTCHA completed provider=" + c2531n.m4753a());
                    ((C7703r) c2475j.m4692b()).m13344c0(c2531n);
                }
                return C0900B.f3255a;
            case 4:
                C2166M4 c2166m42 = (C2166M4) this.f9588n;
                C2208P4 c2208p4 = (C2208P4) obj;
                AbstractC5444k.m9028h(c2208p4, "it");
                C2180N4 c2180n4 = C2180N4.f7940a;
                long j9 = c2166m42.f7885a;
                synchronized (c2180n4) {
                    c0911j = C2180N4.f7945f;
                }
                if (c0911j != null) {
                    C0911j c0911j2 = ((C2166M4) c0911j.f3268m).f7885a == j9 ? c0911j : null;
                    if (c0911j2 != null && (c2166m4 = (C2166M4) c0911j2.f3268m) != null) {
                        C3057n0.m5402f(C3057n0.f11008a, "cloudflare", "cloudflare.challenge.solved", AbstractC10303E.m16471y("host", c2166m4.f7886b), 8);
                        c2180n4.m4337a(j9, c2208p4);
                    }
                }
                return C0900B.f3255a;
            case 5:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                ((C3693q) this.f9588n).f13405a.setValue(Boolean.valueOf(enumC10262u.m16368b() || enumC10262u.m16367a()));
                return C0900B.f3255a;
            case 6:
                EpisodeItem episodeItem2 = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem2, "it");
                return Boolean.valueOf(EpisodeMetadataKt.episodeIsUnaired$default(episodeItem2, (Media) this.f9588n, 0L, null, 12, null));
            case 7:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                ArrayList arrayList = (ArrayList) this.f9588n;
                interfaceC0425y.mo988c(arrayList.size(), null, new C1012Z(6, arrayList, false), new C6928a(new C0506n(i8, arrayList), true, -632812321));
                return C0900B.f3255a;
            case 8:
                C3223k c3223k = (C3223k) obj;
                AbstractC3234v.m5635f(c3223k, (String) this.f9588n);
                AbstractC3234v.m5639j(c3223k, 5);
                return C0900B.f3255a;
            case 9:
                ((C8936f) this.f9588n).f37457w = true;
                return C0900B.f3255a;
            case 10:
                C11137a c11137a = (C11137a) obj;
                AbstractC5444k.m9028h(c11137a, "$this$buildSerialDescriptor");
                ((C11571O) this.f9588n).getClass();
                c11137a.f47415b = C1157z.f3959m;
                return C0900B.f3255a;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5159d0(C2880c2.f10347y2, booleanValue, C2880c2.f10324u);
                C4503d c4503d = C1907a.f6882a;
                Context context = (Context) this.f9588n;
                C1907a.m3941b(context, booleanValue);
                if (booleanValue) {
                    AbstractC1922p.m3962b(context);
                    C1907a.m3940a(context);
                } else {
                    AbstractC1913g.m3949a();
                }
                return C0900B.f3255a;
        }
    }
}
