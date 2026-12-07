#include <jni.h>

#include <NeoNative/Registry.hpp>

extern "C"
JNIEXPORT jboolean JNICALL
Java_com_geode_launcher_utils_GeodeUtils_nativeInitialize(
    JNIEnv*,
    jclass,
    jlong hostPointer
) {
    if (!hostPointer)
        return JNI_FALSE;

    auto* host =
        reinterpret_cast<const NeoNativeHostV1*>(
            hostPointer
        );

    return neo::Registry::get().initialize(host)
        ? JNI_TRUE
        : JNI_FALSE;
}
