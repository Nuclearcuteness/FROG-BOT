package p150R4;

import com.anilili.MiruroApp;
import org.chromium.net.UrlRequest;
import p091K4.C2294V9;
import p186V6.InterfaceC5040a;
import p188W.C5173z;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p282g5.AbstractC7502h;
import p282g5.C7511q;
import p304j$.time.format.DateTimeFormatter;
import p320k5.C9235a7;
import p333m0.AbstractC10102f;
import p420w4.C11806g0;
import p423w7.C11839C;
import p423w7.C11842F;
import p423w7.C11851h;
import p423w7.C11864u;
import p423w7.C11867x;
import p449z7.C12469C;
import p449z7.C12470D;

/* renamed from: R4.T */
/* loaded from: classes.dex */
public final /* synthetic */ class C3829T implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f13906m;

    public /* synthetic */ C3829T(int i8) {
        this.f13906m = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f13906m) {
            case 0:
                C5173z c5173z = AbstractC3853Z.f14014a;
                return Boolean.TRUE;
            case 1:
                return new C2294V9(25);
            case 2:
                return new C6450e(0);
            case 3:
                return new C3863b0();
            case 4:
                return AbstractC3836U2.f13938b;
            case 5:
                DateTimeFormatter dateTimeFormatter = AbstractC3836U2.f13937a;
                return Boolean.TRUE;
            case 6:
                return new C12470D(new C12469C());
            case 7:
                return AbstractC7502h.m13019a(new C7511q(null, null, null, null, 63), null);
            case 8:
                return null;
            case 9:
                int i8 = MiruroApp.f26538n;
                C12470D c12470d = AbstractC10102f.f43270b;
                if (c12470d == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a = c12470d.m19709a();
                m19709a.f52525k = null;
                C9235a7 c9235a7 = C9235a7.f38924a;
                m19709a.f52518d.add(C9235a7.m15388e());
                m19709a.f52517c.add(new C11806g0());
                return new C12470D(m19709a);
            case 10:
                return C11842F.f50137b;
            case 11:
                return C11867x.f50182a.getDescriptor();
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return C11864u.f50181b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return C11839C.f50135b;
            default:
                return C11851h.f50151b;
        }
    }
}
