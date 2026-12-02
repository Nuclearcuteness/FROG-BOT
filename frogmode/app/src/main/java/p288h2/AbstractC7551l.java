package p288h2;

import android.media.AudioProfile;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.TrackChangeEvent;
import android.view.autofill.AutofillId;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;

/* renamed from: h2.l */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC7551l {
    /* renamed from: c */
    public static /* bridge */ /* synthetic */ AudioProfile m13124c(Object obj) {
        return (AudioProfile) obj;
    }

    /* renamed from: e */
    public static /* synthetic */ NetworkEvent.Builder m13126e() {
        return new NetworkEvent.Builder();
    }

    /* renamed from: f */
    public static /* synthetic */ PlaybackErrorEvent.Builder m13127f() {
        return new PlaybackErrorEvent.Builder();
    }

    /* renamed from: g */
    public static /* synthetic */ TrackChangeEvent.Builder m13128g(int i8) {
        return new TrackChangeEvent.Builder(i8);
    }

    /* renamed from: k */
    public static /* synthetic */ ViewTranslationRequest.Builder m13132k(AutofillId autofillId, long j8) {
        return new ViewTranslationRequest.Builder(autofillId, j8);
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ ViewTranslationResponse m13134m(Object obj) {
        return (ViewTranslationResponse) obj;
    }

    /* renamed from: n */
    public static /* synthetic */ void m13135n() {
    }
}
