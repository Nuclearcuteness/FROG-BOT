package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import com.frogmode.skeleton.R;
import p038E3.AbstractC0762X;
import p181V1.AbstractC4881d;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p316k1.AbstractC8970b;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.E */
/* loaded from: classes3.dex */
public abstract class AbstractC6238E extends AbstractC0762X {

    /* renamed from: t */
    public C12066A f24989t;

    /* renamed from: u */
    public final ImageButton f24990u;

    /* renamed from: v */
    public final MediaRouteVolumeSlider f24991v;

    /* renamed from: w */
    public final /* synthetic */ DialogC6247N f24992w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6238E(DialogC6247N dialogC6247N, View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
        super(view);
        int m15037v;
        int m15037v2;
        this.f24992w = dialogC6247N;
        this.f24990u = imageButton;
        this.f24991v = mediaRouteVolumeSlider;
        Context context = dialogC6247N.f25080z;
        Drawable m11028R = AbstractC6437i.m11028R(AbstractC6537b.m11485D(context, R.drawable.mr_cast_mute_button));
        if (AbstractC4881d.m8079M(context)) {
            m11028R.setTint(AbstractC8970b.m15037v(context, R.color.mr_dynamic_dialog_icon_light));
        }
        imageButton.setImageDrawable(m11028R);
        Context context2 = dialogC6247N.f25080z;
        if (AbstractC4881d.m8079M(context2)) {
            m15037v = AbstractC8970b.m15037v(context2, R.color.mr_cast_progressbar_progress_and_thumb_light);
            m15037v2 = AbstractC8970b.m15037v(context2, R.color.mr_cast_progressbar_background_light);
        } else {
            m15037v = AbstractC8970b.m15037v(context2, R.color.mr_cast_progressbar_progress_and_thumb_dark);
            m15037v2 = AbstractC8970b.m15037v(context2, R.color.mr_cast_progressbar_background_dark);
        }
        mediaRouteVolumeSlider.m10634a(m15037v, m15037v2);
    }

    /* renamed from: p */
    public final void m10616p(C12066A c12066a) {
        this.f24989t = c12066a;
        int i8 = c12066a.f50921o;
        boolean z8 = i8 == 0;
        ImageButton imageButton = this.f24990u;
        imageButton.setActivated(z8);
        imageButton.setOnClickListener(new ViewOnClickListenerC6237D(0, this));
        C12066A c12066a2 = this.f24989t;
        MediaRouteVolumeSlider mediaRouteVolumeSlider = this.f24991v;
        mediaRouteVolumeSlider.setTag(c12066a2);
        mediaRouteVolumeSlider.setMax(c12066a.f50922p);
        mediaRouteVolumeSlider.setProgress(i8);
        mediaRouteVolumeSlider.setOnSeekBarChangeListener(this.f24992w.f25047G);
    }

    /* renamed from: q */
    public final void m10617q(boolean z8) {
        ImageButton imageButton = this.f24990u;
        if (imageButton.isActivated() == z8) {
            return;
        }
        imageButton.setActivated(z8);
        DialogC6247N dialogC6247N = this.f24992w;
        if (z8) {
            dialogC6247N.f25050J.put(this.f24989t.f50909c, Integer.valueOf(this.f24991v.getProgress()));
        } else {
            dialogC6247N.f25050J.remove(this.f24989t.f50909c);
        }
    }
}
