package p256d4;

import androidx.work.impl.WorkDatabase;
import p041E6.C0900B;
import p174U3.AbstractC4748j;
import p174U3.C4757s;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: d4.b */
/* loaded from: classes.dex */
public final class C6835b extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f27367n = 1;

    /* renamed from: o */
    public final /* synthetic */ C4757s f27368o;

    /* renamed from: p */
    public final /* synthetic */ String f27369p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6835b(C4757s c4757s, String str) {
        super(0);
        this.f27368o = c4757s;
        this.f27369p = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f27367n) {
            case 0:
                String str = this.f27369p;
                AbstractC5444k.m9028h(str, "name");
                C4757s c4757s = this.f27368o;
                AbstractC5444k.m9028h(c4757s, "workManagerImpl");
                WorkDatabase workDatabase = c4757s.f18820c;
                AbstractC5444k.m9027g(workDatabase, "workManagerImpl.workDatabase");
                workDatabase.m10826p(new RunnableC6834a(workDatabase, str, c4757s, 0));
                AbstractC4748j.m7845b(c4757s.f18819b, c4757s.f18820c, c4757s.f18822e);
                break;
            default:
                C4757s c4757s2 = this.f27368o;
                WorkDatabase workDatabase2 = c4757s2.f18820c;
                AbstractC5444k.m9027g(workDatabase2, "workManagerImpl.workDatabase");
                workDatabase2.m10826p(new RunnableC6834a(workDatabase2, this.f27369p, c4757s2, 1));
                AbstractC4748j.m7845b(c4757s2.f18819b, c4757s2.f18820c, c4757s2.f18822e);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6835b(String str, C4757s c4757s) {
        super(0);
        this.f27369p = str;
        this.f27368o = c4757s;
    }
}
