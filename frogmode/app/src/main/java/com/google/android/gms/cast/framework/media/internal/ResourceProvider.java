package com.google.android.gms.cast.framework.media.internal;

import androidx.annotation.Keep;
import com.frogmode.skeleton.R;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p159S4.AbstractC4069E1;

/* loaded from: classes3.dex */
public final class ResourceProvider {

    /* renamed from: a */
    public static final Map f26679a;

    static {
        HashMap hashMap = new HashMap();
        AbstractC4069E1.m7232r(R.drawable.cast_ic_notification_small_icon, hashMap, "smallIconDrawableResId", R.drawable.cast_ic_notification_stop_live_stream, "stopLiveStreamDrawableResId");
        AbstractC4069E1.m7232r(R.drawable.cast_ic_notification_pause, hashMap, "pauseDrawableResId", R.drawable.cast_ic_notification_play, "playDrawableResId");
        AbstractC4069E1.m7232r(R.drawable.cast_ic_notification_skip_next, hashMap, "skipNextDrawableResId", R.drawable.cast_ic_notification_skip_prev, "skipPrevDrawableResId");
        AbstractC4069E1.m7232r(R.drawable.cast_ic_notification_forward, hashMap, "forwardDrawableResId", R.drawable.cast_ic_notification_forward10, "forward10DrawableResId");
        AbstractC4069E1.m7232r(R.drawable.cast_ic_notification_forward30, hashMap, "forward30DrawableResId", R.drawable.cast_ic_notification_rewind, "rewindDrawableResId");
        AbstractC4069E1.m7232r(R.drawable.cast_ic_notification_rewind10, hashMap, "rewind10DrawableResId", R.drawable.cast_ic_notification_rewind30, "rewind30DrawableResId");
        AbstractC4069E1.m7232r(R.drawable.cast_ic_notification_disconnect, hashMap, "disconnectDrawableResId", R.dimen.cast_notification_image_size, "notificationImageSizeDimenResId");
        AbstractC4069E1.m7232r(R.string.cast_casting_to_device, hashMap, "castingToDeviceStringResId", R.string.cast_stop_live_stream, "stopLiveStreamStringResId");
        AbstractC4069E1.m7232r(R.string.cast_pause, hashMap, "pauseStringResId", R.string.cast_play, "playStringResId");
        AbstractC4069E1.m7232r(R.string.cast_skip_next, hashMap, "skipNextStringResId", R.string.cast_skip_prev, "skipPrevStringResId");
        AbstractC4069E1.m7232r(R.string.cast_forward, hashMap, "forwardStringResId", R.string.cast_forward_10, "forward10StringResId");
        AbstractC4069E1.m7232r(R.string.cast_forward_30, hashMap, "forward30StringResId", R.string.cast_rewind, "rewindStringResId");
        AbstractC4069E1.m7232r(R.string.cast_rewind_10, hashMap, "rewind10StringResId", R.string.cast_rewind_30, "rewind30StringResId");
        hashMap.put("disconnectStringResId", Integer.valueOf(R.string.cast_disconnect));
        f26679a = Collections.unmodifiableMap(hashMap);
    }

    @Keep
    public static Integer findResourceByName(String str) {
        if (str == null) {
            return null;
        }
        return (Integer) f26679a.get(str);
    }
}
