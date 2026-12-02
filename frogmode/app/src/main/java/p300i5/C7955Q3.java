package p300i5;

import p008B.AbstractC0203L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;

/* renamed from: i5.Q3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7955Q3 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public static final C7955Q3 f33235u = new C7955Q3(1, AbstractC7972S3.class, "sleepTimerSegmentLabel", "sleepTimerSegmentLabel(I)Ljava/lang/String;", 1);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int intValue = ((Number) obj).intValue();
        return intValue == 0 ? "Off" : intValue % 60 == 0 ? AbstractC0203L.m511l(intValue / 60, "h") : AbstractC0203L.m511l(intValue, "m");
    }
}
