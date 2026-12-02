package p138Q1;

import android.media.VolumeProvider;
import p012B3.C0335e;
import p199X1.AbstractC5617G;
import p335m2.C10127h;
import p396t3.C11022I0;
import p396t3.RunnableC11020H0;
import p436y3.C12112x;
import p436y3.RunnableC12110v;

/* renamed from: Q1.d */
/* loaded from: classes3.dex */
public final class C3649d extends VolumeProvider {

    /* renamed from: a */
    public final /* synthetic */ int f13238a;

    /* renamed from: b */
    public final /* synthetic */ Object f13239b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3649d(Object obj, int i8, int i9, int i10, String str, int i11) {
        super(i8, i9, i10, str);
        this.f13238a = i11;
        this.f13239b = obj;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i8) {
        switch (this.f13238a) {
            case 0:
                C0335e c0335e = (C0335e) this.f13239b;
                C12112x c12112x = (C12112x) ((C10127h) c0335e.f1111f).f43376p;
                c12112x.f51093n.post(new RunnableC12110v(c0335e, i8, 1));
                break;
            default:
                C11022I0 c11022i0 = (C11022I0) this.f13239b;
                AbstractC5617G.m9285b0(c11022i0.f46859f, new RunnableC11020H0(c11022i0.f46860g, i8, 1));
                break;
        }
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i8) {
        switch (this.f13238a) {
            case 0:
                C0335e c0335e = (C0335e) this.f13239b;
                C12112x c12112x = (C12112x) ((C10127h) c0335e.f1111f).f43376p;
                c12112x.f51093n.post(new RunnableC12110v(c0335e, i8, 0));
                break;
            default:
                C11022I0 c11022i0 = (C11022I0) this.f13239b;
                AbstractC5617G.m9285b0(c11022i0.f46859f, new RunnableC11020H0(c11022i0.f46860g, i8, 0));
                break;
        }
    }
}
