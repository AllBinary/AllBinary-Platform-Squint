;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles

(ns OpenGLUtil (:require-macros [JR]))

(JR/register 'OpenGLUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :renderStrings nil)
  (JR/fdefault this :canvasStrings nil)
  (JR/fdefault this :displayInfoSingleton nil)
  (JR/fdefault this :preResourceImageUtil nil)
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :anyType nil)
  (JR/fdefault this :list nil)
  (JR/fdefault this :runnableList nil)
  (JR/fdefault this :created false)
  (JR/fdefault this :surfaceCreatedAndInitialized false)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :renderStrings (JR/scall 'RendererStrings :jm_getInstance_0))
    (JR/fset this :canvasStrings (JR/scall 'CanvasStrings :jm_getInstance_0))
    (JR/fset this :displayInfoSingleton (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
    (JR/fset this :preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :anyType (SynchObject/jnew_0))
    (JR/fset this :list (BasicArrayListD/jnew_0))
    (JR/fset this :runnableList (BasicArrayListD/jnew_0))
    (JR/fset this :created false)
    (JR/fset this :surfaceCreatedAndInitialized false)
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLUtil/jstatic_instance)))

    
(defn jm_onSurfaceCreated_1 [this p_gl]
  (let [ l_gl (volatile! p_gl) l_e (volatile! nil)]
        (try (do
            (if (not (JR/fget this :created))
                (do
                (JR/fset this :created true)
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START_LABEL)) (JR/s (JR/to-string-of (JR/scall 'OpenGLCapabilities :jm_getInstance_0)))) this (JR/fget (JR/fget this :renderStrings) :ON_SURFACE_CREATED)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :renderStrings) :ON_SURFACE_CREATED) @l_e)) :else (throw jt)))))))
(JR/signature 'OpenGLUtil :jm_onSurfaceCreated_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_onSurfaceCreated_1)

    
(defn jm_onSurfaceCreated_2 [this p_gl p_loadTextures]
  (let [ l_gl (volatile! p_gl) l_loadTextures (volatile! p_loadTextures) l_e (volatile! nil)]
        (try (do
            (JR/invoke @l_loadTextures :jm_load_1 @l_gl)
            (JR/invoke (JR/scall 'OpenGLLogUtil :jm_getInstance_0) :jm_logError_1 @l_gl))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :renderStrings) :ON_SURFACE_CREATED) @l_e)) :else (throw jt)))))))
(JR/signature 'OpenGLUtil :jm_onSurfaceCreated_2 "Ljavax/microedition/khronos/opengles/GL10;Lorg/allbinary/device/LoadTextures;" 'jm_onSurfaceCreated_2)

    
(defn jm_onSurfaceChanged_2 [this p_gl p_graphics]
  (let [ l_gl (volatile! p_gl) l_graphics (volatile! p_graphics) l_progressCanvas (volatile! nil)]
        (if (not (JR/fget this :surfaceCreatedAndInitialized))
            (do
            (JR/invoke @l_graphics :jm_init_0)
            (JR/fset this :surfaceCreatedAndInitialized true)))
        (JR/invoke @l_graphics :jm_update_0)
        (vreset! l_progressCanvas (JR/scall 'ProgressCanvasFactory :jm_getInstance_0))
        (JR/invoke @l_progressCanvas :jm_update_1 @l_graphics)
        (JR/invoke (JR/scall 'OpenGLImageCacheFactory :jm_getInstance_0) :jm_update_1 @l_gl)
        (JR/invoke this :jm_processRunnables_0)
        (JR/invoke this :jm_set_1 @l_gl)))
(JR/signature 'OpenGLUtil :jm_onSurfaceChanged_2 "Ljavax/microedition/khronos/opengles/GL10;Lorg/allbinary/device/OpenGLESGraphics;" 'jm_onSurfaceChanged_2)

    
(defn jm_addImage_1 [this p_image]
  (let [ l_image (volatile! p_image) l_encapsulateImage (volatile! nil)](JR/method
        (vreset! l_encapsulateImage (JR/invoke (JR/fget this :preResourceImageUtil) :jm_encapsulate_1 @l_image))
        (if (not (JR/eq @l_encapsulateImage @l_image))
            (do
            (JR/locking (JR/fget this :anyType)
                (JR/invoke (JR/fget this :list) :jm_add_1 @l_encapsulateImage))
            (JR/jreturn @l_encapsulateImage)))
        @l_image)))
(JR/signature 'OpenGLUtil :jm_addImage_1 "Ljavax/microedition/lcdui/Image;" 'jm_addImage_1)

    
(defn jm_clear_0 [this]
  (let []
        (JR/locking (JR/fget this :anyType)
            (JR/invoke (JR/fget this :list) :jm_clear_0))))

    
(defn jm_addRunnable_1 [this p_runnable]
  (let [ l_runnable (volatile! p_runnable)]
        (JR/locking (JR/fget this :lockObject)
            (if (not (JR/invoke (JR/fget this :runnableList) :jm_contains_1 @l_runnable))
                (do
                (JR/invoke (JR/fget this :runnableList) :jm_add_1 @l_runnable)
                (JR/invoke (JR/fget this :displayInfoSingleton) :jm_add_1 (JR/fget (JR/fget this :canvasStrings) :SCALED_IMAGES)))))))
(JR/signature 'OpenGLUtil :jm_addRunnable_1 "Ljava/lang/Runnable;" 'jm_addRunnable_1)

    
(defn jm_processRunnables_0 [this]
  (let [ l_runnable (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_runnable nil)
            (vreset! l_size (JR/invoke (JR/fget this :runnableList) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_runnable (JR/invoke (JR/fget this :runnableList) :jm_get_1 @l_index))
                (JR/invoke @l_runnable :jm_run_0)))
            (JR/invoke (JR/fget this :runnableList) :jm_clear_0))))

    
(defn jm_set_1 [this p_gl]
  (let [ l_gl (volatile! p_gl) l_size (volatile! nil) l_image (volatile! nil) l_index2 (volatile! nil)]
        (vreset! l_size (JR/invoke (JR/fget this :list) :jm_size_0))
        (vreset! l_image nil)
        (do (vreset! l_index2 0)
            (JR/jfor false false (< @l_index2 @l_size) (do (JR/vinc l_index2 1 :int false))
            (vreset! l_image (JR/invoke (JR/fget this :list) :jm_get_1 @l_index2))
            (JR/invoke @l_image :jm_set_1 @l_gl)))))
(JR/signature 'OpenGLUtil :jm_set_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_set_1)



