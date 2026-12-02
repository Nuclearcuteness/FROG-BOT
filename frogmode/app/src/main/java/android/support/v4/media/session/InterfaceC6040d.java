package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.view.KeyEvent;

/* renamed from: android.support.v4.media.session.d */
/* loaded from: classes3.dex */
public interface InterfaceC6040d extends IInterface {
    /* renamed from: A */
    void mo9970A(String str, Bundle bundle);

    /* renamed from: C */
    void mo9963C(InterfaceC6038b interfaceC6038b);

    /* renamed from: C0 */
    void mo9971C0();

    /* renamed from: D */
    void mo9972D(RatingCompat ratingCompat, Bundle bundle);

    /* renamed from: E0 */
    void mo9973E0(int i8, int i9);

    /* renamed from: G */
    void mo9974G(MediaDescriptionCompat mediaDescriptionCompat, int i8);

    /* renamed from: G0 */
    void mo9975G0();

    /* renamed from: J */
    String mo9976J();

    /* renamed from: J0 */
    CharSequence mo9977J0();

    /* renamed from: L */
    void mo9978L(boolean z8);

    /* renamed from: M */
    void mo9979M(RatingCompat ratingCompat);

    /* renamed from: N1 */
    boolean mo9980N1(KeyEvent keyEvent);

    /* renamed from: O0 */
    MediaMetadataCompat mo9964O0();

    /* renamed from: P */
    void mo9981P(Uri uri, Bundle bundle);

    /* renamed from: P0 */
    void mo9982P0(String str, Bundle bundle);

    /* renamed from: R0 */
    Bundle mo9983R0();

    /* renamed from: S0 */
    void mo9965S0(InterfaceC6038b interfaceC6038b);

    /* renamed from: V */
    void mo9984V(MediaDescriptionCompat mediaDescriptionCompat);

    /* renamed from: X */
    boolean mo9985X();

    /* renamed from: Y */
    void mo9986Y(MediaDescriptionCompat mediaDescriptionCompat);

    /* renamed from: a1 */
    void mo9987a1(String str, Bundle bundle);

    /* renamed from: b */
    PlaybackStateCompat mo9966b();

    /* renamed from: c */
    void mo9988c();

    /* renamed from: c0 */
    PendingIntent mo9967c0();

    /* renamed from: d */
    int mo9989d();

    /* renamed from: e */
    void mo9990e(float f8);

    /* renamed from: e1 */
    void mo9991e1(long j8);

    /* renamed from: f0 */
    void mo9992f0(int i8);

    /* renamed from: f1 */
    void mo9993f1(String str, Bundle bundle);

    /* renamed from: g0 */
    void mo9994g0();

    /* renamed from: h */
    void mo9968h();

    /* renamed from: h1 */
    void mo9995h1(int i8, int i9);

    /* renamed from: i */
    void mo9996i(int i8);

    /* renamed from: i0 */
    void mo9997i0(String str, Bundle bundle);

    /* renamed from: i1 */
    ParcelableVolumeInfo mo9998i1();

    /* renamed from: j */
    void mo9969j();

    /* renamed from: l */
    void mo9999l(long j8);

    /* renamed from: n */
    int mo10000n();

    /* renamed from: n1 */
    void mo10001n1();

    void next();

    /* renamed from: o */
    void mo10002o();

    /* renamed from: p */
    long mo10003p();

    void previous();

    /* renamed from: q */
    Bundle mo10004q();

    /* renamed from: q1 */
    void mo10005q1(Uri uri, Bundle bundle);

    /* renamed from: s */
    String mo10006s();

    void stop();

    /* renamed from: w1 */
    void mo10007w1(int i8);

    /* renamed from: z0 */
    void mo10008z0(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper);
}
