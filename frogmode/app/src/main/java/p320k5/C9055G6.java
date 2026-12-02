package p320k5;

import com.frogmode.skeleton.OfflineMediaWorker;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p239b5.AbstractC6419w;

/* renamed from: k5.G6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9055G6 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f37904u;

    /* renamed from: v */
    public final /* synthetic */ Object f37905v;

    /* renamed from: w */
    public final /* synthetic */ int f37906w;

    /* renamed from: x */
    public final /* synthetic */ Object f37907x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9055G6(int i8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z) {
        super(1, AbstractC5443j.class, "type", "PinPad$type(ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;C)V", 0);
        this.f37904u = 3;
        this.f37906w = i8;
        this.f37905v = interfaceC5042c;
        this.f37907x = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f37904u) {
            case 0:
                int intValue = ((Number) obj).intValue();
                C9073I6.m15218s((OfflineMediaWorker) this.f37905v, this.f37906w, (C9462y6) this.f37907x, intValue);
                break;
            case 1:
                int intValue2 = ((Number) obj).intValue();
                C9073I6.m15218s((OfflineMediaWorker) this.f37905v, this.f37906w, (C9462y6) this.f37907x, intValue2);
                break;
            case 2:
                int intValue3 = ((Number) obj).intValue();
                C9073I6.m15218s((OfflineMediaWorker) this.f37905v, this.f37906w, (C9462y6) this.f37907x, intValue3);
                break;
            default:
                char charValue = ((Character) obj).charValue();
                AbstractC6419w.m10974g(this.f37906w, (InterfaceC5042c) this.f37905v, (InterfaceC5122Z) this.f37907x, charValue);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9055G6(OfflineMediaWorker offlineMediaWorker, int i8, C9462y6 c9462y6, int i9) {
        super(1, AbstractC5443j.class, "progress", "invokeSuspend$lambda$7$progress(Lcom/frogmode/skeleton/OfflineMediaWorker;ILcom/frogmode/skeleton/OfflineMedia;I)V", 0);
        this.f37904u = i9;
        switch (i9) {
            case 1:
                this.f37905v = offlineMediaWorker;
                this.f37906w = i8;
                this.f37907x = c9462y6;
                super(1, AbstractC5443j.class, "progress", "invokeSuspend$lambda$7$progress(Lcom/frogmode/skeleton/OfflineMediaWorker;ILcom/frogmode/skeleton/OfflineMedia;I)V", 0);
                break;
            case 2:
                this.f37905v = offlineMediaWorker;
                this.f37906w = i8;
                this.f37907x = c9462y6;
                super(1, AbstractC5443j.class, "progress", "invokeSuspend$lambda$7$progress(Lcom/frogmode/skeleton/OfflineMediaWorker;ILcom/frogmode/skeleton/OfflineMedia;I)V", 0);
                break;
            default:
                this.f37905v = offlineMediaWorker;
                this.f37906w = i8;
                this.f37907x = c9462y6;
                break;
        }
    }
}
