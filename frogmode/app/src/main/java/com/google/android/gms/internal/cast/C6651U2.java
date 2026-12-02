package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.U2 */
/* loaded from: classes3.dex */
public final class C6651U2 extends AbstractC6655V2 {
    @Override // com.google.android.gms.internal.cast.AbstractC6655V2
    /* renamed from: a */
    public final double mo11878a(long j8, Object obj) {
        return Double.longBitsToDouble(this.f26904a.getLong(obj, j8));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6655V2
    /* renamed from: b */
    public final float mo11879b(long j8, Object obj) {
        return Float.intBitsToFloat(this.f26904a.getInt(obj, j8));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6655V2
    /* renamed from: c */
    public final void mo11880c(Object obj, long j8, boolean z8) {
        if (AbstractC6659W2.f26921g) {
            AbstractC6659W2.m11888b(obj, j8, z8 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC6659W2.m11889c(obj, j8, z8 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6655V2
    /* renamed from: d */
    public final void mo11881d(Object obj, long j8, byte b8) {
        if (AbstractC6659W2.f26921g) {
            AbstractC6659W2.m11888b(obj, j8, b8);
        } else {
            AbstractC6659W2.m11889c(obj, j8, b8);
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6655V2
    /* renamed from: e */
    public final void mo11882e(Object obj, long j8, double d8) {
        this.f26904a.putLong(obj, j8, Double.doubleToLongBits(d8));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6655V2
    /* renamed from: f */
    public final void mo11883f(Object obj, long j8, float f8) {
        this.f26904a.putInt(obj, j8, Float.floatToIntBits(f8));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6655V2
    /* renamed from: g */
    public final boolean mo11884g(long j8, Object obj) {
        return AbstractC6659W2.f26921g ? AbstractC6659W2.m11898l(j8, obj) : AbstractC6659W2.m11899m(j8, obj);
    }
}
