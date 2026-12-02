package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.C1 */
/* loaded from: classes3.dex */
public final class C6579C1 extends Throwable {

    /* renamed from: m */
    public final /* synthetic */ int f26746m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6579C1(String str, int i8) {
        super(str);
        this.f26746m = i8;
    }

    /* renamed from: a */
    private final synchronized Throwable m11746a() {
        return this;
    }

    /* renamed from: b */
    private final synchronized Throwable m11747b() {
        return this;
    }

    /* renamed from: c */
    private final synchronized Throwable m11748c() {
        return this;
    }

    /* renamed from: d */
    private final synchronized Throwable m11749d() {
        return this;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        switch (this.f26746m) {
            case 0:
                m11746a();
                break;
            case 1:
                m11747b();
                break;
            case 2:
                m11748c();
                break;
            default:
                m11749d();
                break;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6579C1() {
        super("Failure occurred while trying to finish a future.");
        this.f26746m = 1;
    }
}
