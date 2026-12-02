package p150R4;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p050F6.C1120B;
import p050F6.C1157z;
import p100L4.EnumC2941u;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p193W4.EnumC5375m2;
import p228a5.EnumC6008s;
import p442z0.AbstractC12295c;
import p446z4.EnumC12436d;

/* renamed from: R4.x1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3974x1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14624m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f14625n;

    public /* synthetic */ C3974x1(InterfaceC5042c interfaceC5042c, int i8) {
        this.f14624m = i8;
        this.f14625n = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f14624m) {
            case 0:
                this.f14625n.mo350c("");
                break;
            case 1:
                this.f14625n.mo350c("");
                break;
            case 2:
                this.f14625n.mo350c("");
                break;
            case 3:
                this.f14625n.mo350c(' ');
                break;
            case 4:
                this.f14625n.mo350c(Boolean.TRUE);
                break;
            case 5:
                this.f14625n.mo350c(EnumC5375m2.f21813o);
                break;
            case 6:
                this.f14625n.mo350c(EnumC5375m2.f21814p);
                break;
            case 7:
                this.f14625n.mo350c("anilist");
                break;
            case 8:
                this.f14625n.mo350c("mal");
                break;
            case 9:
                this.f14625n.mo350c(EnumC6008s.f23869o);
                break;
            case 10:
                this.f14625n.mo350c(EnumC6008s.f23870p);
                break;
            case 11:
                this.f14625n.mo350c(EnumC12436d.f52428o);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                this.f14625n.mo350c(EnumC12436d.f52429p);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                this.f14625n.mo350c(EnumC6008s.f23869o);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                this.f14625n.mo350c(EnumC6008s.f23870p);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                this.f14625n.mo350c('0');
                break;
            case 16:
                this.f14625n.mo350c(-1L);
                break;
            case 17:
                this.f14625n.mo350c(1L);
                break;
            case 18:
                this.f14625n.mo350c(C1120B.f3914m);
                break;
            case 19:
                this.f14625n.mo350c(C1157z.f3959m);
                break;
            case 20:
                this.f14625n.mo350c(-10000L);
                break;
            case 21:
                this.f14625n.mo350c(10000L);
                break;
            case 22:
                this.f14625n.mo350c(0L);
                break;
            case 23:
                C3057n0.f11008a.m5415e("PlayerSurface TV control rewind");
                this.f14625n.mo350c(-10000L);
                break;
            case 24:
                C3057n0.f11008a.m5415e("PlayerSurface TV control forward");
                this.f14625n.mo350c(10000L);
                break;
            case 25:
                this.f14625n.mo350c(null);
                break;
            case 26:
                this.f14625n.mo350c(1);
                break;
            case 27:
                this.f14625n.mo350c(EnumC2941u.f10623o);
                break;
            case 28:
                this.f14625n.mo350c(EnumC2941u.f10624p);
                break;
            default:
                this.f14625n.mo350c("");
                break;
        }
        return C0900B.f3255a;
    }
}
