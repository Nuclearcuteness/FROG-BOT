package p293h7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: h7.e */
/* loaded from: classes.dex */
public final class C7677e {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31506b = AtomicIntegerFieldUpdater.newUpdater(C7677e.class, "notCompletedCount$volatile");

    /* renamed from: a */
    public final InterfaceC7641I[] f31507a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C7677e(InterfaceC7641I[] interfaceC7641IArr) {
        this.f31507a = interfaceC7641IArr;
        this.notCompletedCount$volatile = interfaceC7641IArr.length;
    }
}
