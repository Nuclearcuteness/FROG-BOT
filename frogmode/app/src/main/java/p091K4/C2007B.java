package p091K4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5434a;
import p449z7.C12472F;

/* renamed from: K4.B */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2007B extends C5434a implements InterfaceC5044e {

    /* renamed from: t */
    public final /* synthetic */ int f7250t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2007B(int i8, int i9, Class cls, Object obj, String str, String str2) {
        super(i8, i9, cls, obj, str, str2);
        this.f7250t = 3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f7250t) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                AbstractC5444k.m9028h(str, "p0");
                AbstractC5444k.m9028h(str2, "p1");
                ((C12472F) this.f22085m).m19715e(str, str2);
                break;
            case 1:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                AbstractC5444k.m9028h(str3, "p0");
                AbstractC5444k.m9028h(str4, "p1");
                ((C12472F) this.f22085m).m19715e(str3, str4);
                break;
            case 2:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                AbstractC5444k.m9028h(str5, "p0");
                AbstractC5444k.m9028h(str6, "p1");
                ((C12472F) this.f22085m).m19715e(str5, str6);
                break;
            default:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                AbstractC5444k.m9028h(str7, "p0");
                AbstractC5444k.m9028h(str8, "p1");
                ((C12472F) this.f22085m).m19715e(str7, str8);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2007B(C12472F c12472f, int i8) {
        super(2, 8, C12472F.class, c12472f, "header", "header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;");
        this.f7250t = i8;
        switch (i8) {
            case 1:
                super(2, 8, C12472F.class, c12472f, "header", "header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;");
                break;
            case 2:
                super(2, 8, C12472F.class, c12472f, "header", "header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;");
                break;
            default:
                break;
        }
    }
}
