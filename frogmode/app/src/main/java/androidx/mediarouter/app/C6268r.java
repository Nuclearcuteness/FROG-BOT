package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.HashSet;
import p181V1.AbstractC4881d;
import p334m1.AbstractC10109a;
import p436y3.C12066A;
import p436y3.C12068C;

/* renamed from: androidx.mediarouter.app.r */
/* loaded from: classes3.dex */
public final class C6268r extends ArrayAdapter {

    /* renamed from: m */
    public final float f25172m;

    /* renamed from: n */
    public final /* synthetic */ DialogC6269s f25173n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6268r(DialogC6269s dialogC6269s, Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.f25173n = dialogC6269s;
        this.f25172m = AbstractC4881d.m8119y(context);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i8, View view, ViewGroup viewGroup) {
        DialogC6269s dialogC6269s = this.f25173n;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mr_controller_volume_item, viewGroup, false);
        } else {
            DialogC6269s.m10669q((LinearLayout) view.findViewById(R.id.volume_item_container), dialogC6269s.f25202a0);
            View findViewById = view.findViewById(R.id.mr_volume_item_icon);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            int i9 = dialogC6269s.f25201Z;
            layoutParams.width = i9;
            layoutParams.height = i9;
            findViewById.setLayoutParams(layoutParams);
        }
        C12066A c12066a = (C12066A) getItem(i8);
        if (c12066a != null) {
            boolean z8 = c12066a.f50913g;
            TextView textView = (TextView) view.findViewById(R.id.mr_name);
            textView.setEnabled(z8);
            textView.setText(c12066a.f50910d);
            MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(R.id.mr_volume_slider);
            Context context = viewGroup.getContext();
            OverlayListView overlayListView = dialogC6269s.f25192Q;
            int m8118x = AbstractC4881d.m8118x(context);
            if (Color.alpha(m8118x) != 255) {
                m8118x = AbstractC10109a.m16167f(m8118x, ((Integer) overlayListView.getTag()).intValue());
            }
            mediaRouteVolumeSlider.m10634a(m8118x, m8118x);
            mediaRouteVolumeSlider.setTag(c12066a);
            dialogC6269s.f25205d0.put(c12066a, mediaRouteVolumeSlider);
            mediaRouteVolumeSlider.m10635b(!z8);
            mediaRouteVolumeSlider.setEnabled(z8);
            if (z8) {
                if (dialogC6269s.f25186K) {
                    if (((!c12066a.m19228e() || C12068C.m19249h()) ? c12066a.f50920n : 0) == 1) {
                        mediaRouteVolumeSlider.setMax(c12066a.f50922p);
                        mediaRouteVolumeSlider.setProgress(c12066a.f50921o);
                        mediaRouteVolumeSlider.setOnSeekBarChangeListener(dialogC6269s.f25199X);
                    }
                }
                mediaRouteVolumeSlider.setMax(100);
                mediaRouteVolumeSlider.setProgress(100);
                mediaRouteVolumeSlider.setEnabled(false);
            }
            ((ImageView) view.findViewById(R.id.mr_volume_item_icon)).setAlpha(z8 ? 255 : (int) (this.f25172m * 255.0f));
            ((LinearLayout) view.findViewById(R.id.volume_item_container)).setVisibility(dialogC6269s.f25197V.contains(c12066a) ? 4 : 0);
            HashSet hashSet = dialogC6269s.f25195T;
            if (hashSet != null && hashSet.contains(c12066a)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(0L);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                view.clearAnimation();
                view.startAnimation(alphaAnimation);
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i8) {
        return false;
    }
}
