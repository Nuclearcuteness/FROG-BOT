package p437y4;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;

/* renamed from: y4.H0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12137H0 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f51199u;

    /* renamed from: v */
    public final /* synthetic */ String f51200v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12137H0(String str, int i8) {
        super(1, AbstractC5443j.class, "attemptTimeoutFor", "resolveSources$attemptTimeoutFor(Ljava/lang/String;Ljava/lang/String;)J", 0);
        this.f51199u = i8;
        switch (i8) {
            case 1:
                this.f51200v = str;
                super(1, AbstractC5443j.class, "attemptTimeoutFor", "resolveSources$attemptTimeoutFor(Ljava/lang/String;Ljava/lang/String;)J", 0);
                break;
            default:
                this.f51200v = str;
                break;
        }
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f51199u) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "p0");
                return Long.valueOf(C12221l1.m19389O(this.f51200v, str));
            default:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "p0");
                return Long.valueOf(C12221l1.m19389O(this.f51200v, str2));
        }
    }
}
