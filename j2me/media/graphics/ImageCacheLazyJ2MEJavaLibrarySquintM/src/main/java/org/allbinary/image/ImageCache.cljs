;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.image

(ns ImageCache (:require-macros [JR]))

(JR/register 'ImageCache 'ImageCacheBase '[])

(def jsv_NULL_IMAGE_CACHE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_IMAGE_CACHE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_IMAGE_CACHE)
(defn jstatic_set_NULL_IMAGE_CACHE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_IMAGE_CACHE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_IMAGE_CACHE (ImageCache/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :tsUtil nil)
  (JR/fdefault this :concurrentImageLoadingProcessor nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :resourceUtil nil)
  (JR/fdefault this :gameGlobalsFactory nil)
  (JR/fdefault this :gdResources nil)
  (JR/fdefault this :loadNowList nil)
  (JR/fdefault this :loadSoonList nil)
  (JR/fdefault this :loadList nil)
  (JR/fdefault this :loadAfterList nil)
  (JR/fdefault this :lock nil)
  (JR/fdefault this :firstTime false)
  (JR/fdefault this :totalLoaded 0)
  (JR/fdefault this :progressEnded false)
  (JR/fdefault this :hasAnyLazyAnimationFactories false)
  (JR/fdefault this :processor nil)
  (JR/fdefault this :endProcessor nil)
  (JR/fdefault this :LOAD_IMAGE_FOR_ANIMATION nil)
    (JR/fset this :tsUtil (JR/scall 'TsUtil :jm_getInstance_0))
    (JR/fset this :concurrentImageLoadingProcessor (ConcurrentImageLoadingProcessor/jnew_1 this))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :resourceUtil (JR/scall 'ResourceUtil :jm_getInstance_0))
    (JR/fset this :gameGlobalsFactory (JR/scall 'GameGlobalsFactory :jm_getInstance_0))
    (JR/fset this :gdResources (JR/scall 'GDResources :jm_getInstance_0))
    (JR/fset this :loadNowList (BasicArrayListD/jnew_0))
    (JR/fset this :loadSoonList (BasicArrayListD/jnew_0))
    (JR/fset this :loadList (BasicArrayListD/jnew_0))
    (JR/fset this :loadAfterList (BasicArrayListD/jnew_0))
    (JR/fset this :lock (SynchObject/jnew_0))
    (JR/fset this :firstTime true)
    (JR/fset this :totalLoaded 0)
    (JR/fset this :progressEnded false)
    (JR/fset this :hasAnyLazyAnimationFactories false)
    (JR/fset this :processor (ImageCache_FirstProcessor/jnew_0 this))
    (JR/fset this :endProcessor (JR/scall 'Processor :jm_getInstance_0))
    (JR/fset this :LOAD_IMAGE_FOR_ANIMATION "Load Image Animation")
  this)

    
(defn jinit_0 [this]
  (let []
    (ImageCacheBase/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageCache)] (jinit_0 o) o))

    
(defn jm_firstProcess_0 [this]
  (let [ l_logUtil (volatile! nil) l_isHTML (volatile! nil) l_e (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_isHTML (JR/scall 'J2MEUtil :jm_isHTML_0))
        (if @l_isHTML
            (do
            (JR/fset this :processor (JR/scall 'Processor :jm_getInstance_0))
            (JR/fset this :endProcessor (ImageCache_HTMLEndProcessor/jnew_0 this)))
            (do
            (JR/fset this :processor (ImageCache_NotHTMLProcessor/jnew_0 this))
            (JR/fset this :endProcessor (ImageCache_NotHTMLEndProcessor/jnew_0 this))
            (try (do
                (JR/invoke this :jm_runTask_0))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke @l_logUtil :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :END_METHOD_NAME))) :else (throw jt)))))))))

    
(defn jm_addListener_1 [this p_renderer]
  (let [ l_renderer (volatile! p_renderer)]
        nil))
(JR/signature 'ImageCache :jm_addListener_1 "Ljava/lang/Object;" 'jm_addListener_1)

    
(defn jm_waitForLoadNow_0 [this]
  (let [ l_abToGBUtil (volatile! nil) l_abCanvas (volatile! nil)]
        (if (JR/fget this :firstTime)
            (do
            (vreset! l_abToGBUtil (JR/scall 'ABToGBUtil :jm_getInstance_0))
            (vreset! l_abCanvas (JR/fget @l_abToGBUtil :abCanvas))
            (JR/jwhile false false (and (and (JR/invoke (JR/fget this :loadNowList) :jm_isEmpty_0) (or (not (JR/invoke @l_abCanvas :jm_isInitialized_0)) (and (JR/invoke @l_abCanvas :jm_isInitialized_0) (JR/fget this :hasAnyLazyAnimationFactories)))) (not (JR/fget this :progressEnded)))
                (java.lang.Thread/sleep 120))
            (JR/fset this :firstTime false)))))

    
(defn jm_loadImageForAnimation_0 [this]
  (let [ l_lazyImageRotationAnimation (volatile! nil) l_list (volatile! nil) l_size (volatile! nil) l_progressCanvas (volatile! nil) l_isHTML (volatile! nil)](JR/method
        (vreset! l_lazyImageRotationAnimation nil)
        (JR/locking (JR/fget this :lock)
            (if (JR/invoke (JR/fget this :loadNowList) :jm_isEmpty_0)
                (do
                (JR/invoke (JR/fget this :endProcessor) :jm_process_0)
                (if (JR/invoke (JR/fget this :loadSoonList) :jm_isEmpty_0)
                    (do
                    (if (JR/invoke (JR/fget this :loadAfterList) :jm_isEmpty_0)
                        (do
                        (if (JR/fget this :firstTime)
                            (do
                            nil)
                            (if (JR/fget (JR/fget this :gameGlobalsFactory) :newCanvas)
                            (do
                            nil)
                            (do
                            (JR/invoke this :jm_loadNextImage_0))))
                        (JR/jreturn))
                        (do
                        (vreset! l_lazyImageRotationAnimation (JR/invoke (JR/fget this :loadAfterList) :jm_get_1 0))
                        (if (JR/invoke this :jm_loadImageForLazyAnimation_1 @l_lazyImageRotationAnimation)
                            (do
                            (JR/invoke (JR/fget this :loadAfterList) :jm_remove_1 @l_lazyImageRotationAnimation))))))
                    (do
                    (vreset! l_lazyImageRotationAnimation (JR/invoke (JR/fget this :loadSoonList) :jm_get_1 0))
                    (if (JR/invoke this :jm_loadImageForLazyAnimation_1 @l_lazyImageRotationAnimation)
                        (do
                        (JR/invoke (JR/fget this :loadSoonList) :jm_remove_1 @l_lazyImageRotationAnimation)))))
                (JR/jreturn)))
            (vreset! l_lazyImageRotationAnimation (JR/invoke (JR/fget this :loadNowList) :jm_get_1 0)))
        (if (JR/invoke this :jm_loadImageForLazyAnimation_1 @l_lazyImageRotationAnimation)
            (do
            (JR/locking (JR/fget this :lock)
                (JR/invoke (JR/fget this :loadNowList) :jm_remove_1 @l_lazyImageRotationAnimation))
            (if (not (== (JR/fget @l_lazyImageRotationAnimation :layoutIndex) 0))
                (do
                (vreset! l_list (JR/invoke this :jm_getAssociated_1 @l_lazyImageRotationAnimation))
                (JR/locking (JR/fget this :lock)
                    (vreset! l_size (JR/invoke @l_list :jm_size_0))
                    (if (> @l_size 0)
                        (do
                        (JR/invoke (JR/fget this :loadSoonList) :jm_addAllList_1 @l_list))))))
            (vreset! l_progressCanvas (JR/scall 'ProgressCanvasFactory :jm_getInstance_0))
            (vreset! l_isHTML (JR/scall 'J2MEUtil :jm_isHTML_0))
            (if (and (JR/invoke (JR/fget this :loadNowList) :jm_isEmpty_0) (or (not @l_isHTML) (JR/fget this :firstTime)))
                (do
                (JR/invoke @l_progressCanvas :jm_endFromInitialLazyLoadingComplete_0))
                (do
                (if (== (rem (JR/fget this :totalLoaded) 10) 0)
                    (do
                    (JR/invoke @l_progressCanvas :jm_addNormalPortion_2 1 (JR/fget this :LOAD_IMAGE_FOR_ANIMATION)))))))))))

    
(defn jm_loadImages_0 [this]
  (let []
        (JR/jwhile false false (or (not (JR/invoke (JR/fget this :loadList) :jm_isEmpty_0)) (not (JR/invoke (JR/fget this :loadNowList) :jm_isEmpty_0)))
            (JR/invoke this :jm_loadImageForAnimations_0)
            (JR/invoke this :jm_loadNextImage_0))))

    
(defn jm_loadImageForAnimations_0 [this]
  (let []
        (JR/jwhile false false (not (JR/invoke (JR/fget this :loadNowList) :jm_isEmpty_0))
            (JR/invoke this :jm_loadImageForAnimation_0))))

    
(defn jm_loadRemainingAnimations_0 [this]
  (let [ l_lazyImageRotationAnimation (volatile! nil)]
        (JR/jwhile false false (or (not (JR/invoke (JR/fget this :loadAfterList) :jm_isEmpty_0)) (not (JR/invoke (JR/fget this :loadNowList) :jm_isEmpty_0)))
            (JR/jwhile false false (not (JR/invoke (JR/fget this :loadNowList) :jm_isEmpty_0))
                (JR/invoke this :jm_loadImageForAnimation_0))
            (vreset! l_lazyImageRotationAnimation nil)
            (JR/locking (JR/fget this :lock)
                (if (not (JR/invoke (JR/fget this :loadAfterList) :jm_isEmpty_0))
                    (do
                    (vreset! l_lazyImageRotationAnimation (JR/invoke (JR/fget this :loadAfterList) :jm_removeAt_1 0)))))
            (if (some? @l_lazyImageRotationAnimation)
                (do
                (JR/invoke this :jm_loadImageForLazyAnimation_1 @l_lazyImageRotationAnimation))))))

    
(defn jm_loadImageForLazyAnimation_1 [this p_lazyImageRotationAnimation]
  (let [ l_lazyImageRotationAnimation (volatile! p_lazyImageRotationAnimation) l_image (volatile! nil)](JR/method
        (vreset! l_image (JR/invoke (JR/fget @l_lazyImageRotationAnimation :animationInterfaceFactoryInterface) :jm_getImage_0))
        (if (JR/invoke this :jm_loadImage_1 @l_image)
            (do
            (JR/invoke @l_lazyImageRotationAnimation :jm_setRealAnimation_0)
            (JR/jreturn true)))
        false)))
(JR/signature 'ImageCache :jm_loadImageForLazyAnimation_1 "Lorg/allbinary/animation/image/LazyImageRotationAnimation;" 'jm_loadImageForLazyAnimation_1)

    
(defn jm_loadNextImage_0 [this]
  (let [ l_image (volatile! nil)](JR/method
        (vreset! l_image nil)
        (JR/locking (JR/fget this :lock)
            (if (== (JR/invoke (JR/fget this :loadList) :jm_size_0) 0)
                (do
                (JR/jreturn)))
            (vreset! l_image (JR/invoke (JR/fget this :loadList) :jm_removeAt_1 0)))
        (JR/invoke this :jm_loadImage_1 @l_image))))

    
(defn jm_loadImage_1 [this p_image]
  (let [ l_image (volatile! p_image) l_key (volatile! nil) l_image2 (volatile! nil)](JR/method
        (if (JR/invoke @l_image :jm_isReady_0)
            (do
            (JR/jreturn true))
            (do
            (if (some? (JR/invoke @l_image :jm_getImage_0))
                (do
                (if (JR/invoke @l_image :jm_setReady_0)
                    (do
                    (if (JR/invoke @l_image :jm_isReady_0)
                        (do
                        (JR/finc this :totalLoaded 1 :int false)
                        (JR/jreturn true))))))
                (do
                (vreset! l_key (JR/invoke @l_image :jm_getName_0))
                (vreset! l_image2 (JR/invoke this :jm_creatImage_1 @l_key))
                (if (JR/invoke @l_image2 :jm_isReady_0)
                    (do
                    (JR/invoke this :jm_init_2 @l_image @l_image2)
                    (JR/jreturn true))
                    (do
                    (JR/invoke @l_image :jm_setImage_1 (JR/invoke @l_image2 :jm_getImage_0))))))))
        false)))
(JR/signature 'ImageCache :jm_loadImage_1 "Ljavax/microedition/lcdui/Image;" 'jm_loadImage_1)

    
(defn jm_init_2 [this p_image p_image2]
  (let [ l_image (volatile! p_image) l_image2 (volatile! p_image2)]
        (JR/invoke @l_image :jm_init_1 (JR/invoke @l_image2 :jm_getImage_0))))
(JR/signature 'ImageCache :jm_init_2 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;" 'jm_init_2)

    
(defn jm_creatImage_1 [this p_key]
  (let [ l_key (volatile! p_key) l_inputStream (volatile! nil) l_image (volatile! nil)]
        (vreset! l_inputStream (JR/invoke (JR/fget this :resourceUtil) :jm_getResourceAsStream_1 @l_key))
        (vreset! l_image (JR/invoke (JR/scall 'ImageFactory :jm_getInstance_0) :jm_createImageFromInputStream_1 @l_inputStream))
        (JR/invoke @l_image :jm_setName_1 @l_key)
        @l_image))
(JR/signature 'ImageCache :jm_creatImage_1 "Ljava/lang/String;" 'jm_creatImage_1)

    
(defn jm_get_3 [this p_caller p_width p_height]
  (let [ l_caller (volatile! p_caller) l_width (volatile! p_width) l_height (volatile! p_height) l_foundIndex (volatile! nil) l_image (volatile! nil)]
        (vreset! l_foundIndex (JR/invoke this :jm_getIndexWH_2 @l_width @l_height))
        (vreset! l_image (JR/invoke this :jm_getFromAvailable_3 @l_foundIndex @l_width @l_height))
        (if (JR/eq @l_image (JR/sget 'NullImage "NULL_IMAGE"))
            (do
            (JR/fset this :volume (JR/add (JR/fget this :volume) (JR/imul @l_width @l_height)))
            (if (> (JR/fget this :volume) 32000)
                (do
                (JR/invoke (JR/fget this :tsUtil) :jm_gc_0)
                (JR/fset this :volume 0)))
            (vreset! l_image (JR/invoke this :jm_createImage_3 @l_caller @l_width @l_height))
            (if (> (JR/fget this :nextIndex) (int (JR/unchecked-subtract (JR/alen (JR/fget this :widths)) 1)))
                (do
                (if (== @l_foundIndex (int (JR/unchecked-negate (JR/c2i 1))))
                    (do
                    (vreset! l_foundIndex (JR/fget this :nextIndex))
                    (JR/aset* (JR/fget this :widths) (JR/fget this :nextIndex) @l_width)
                    (JR/aset* (JR/fget this :heights) (JR/fget this :nextIndex) @l_height)
                    (JR/finc this :nextIndex 1 :any false)))
                (JR/invoke (JR/aget* (JR/fget this :listOfList) @l_foundIndex) :jm_add_1 @l_image)))))
        @l_image))
(JR/signature 'ImageCache :jm_get_3 "Ljava/lang/String;II" 'jm_get_3)

    
(defn jm_getWithKey_1 [this p_key]
  (let [ l_key (volatile! p_key) l_image (volatile! nil) l_inputStream (volatile! nil) l_e (volatile! nil)]
        (vreset! l_image (JR/invoke this :jm_getImage_1 @l_key))
        (if (JR/eq @l_image (JR/sget 'NullImage "NULL_IMAGE"))
            (do
            (vreset! l_inputStream nil)
            (try (do
                (vreset! l_image (JR/invoke this :jm_createImageFromInputStream_2 @l_key @l_inputStream)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception: Trying Again After GC" this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "InputStream: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_inputStream))) this (JR/fget (JR/fget this :commonStrings) :GET))
                (JR/invoke (JR/fget this :tsUtil) :jm_gc_0)
                (JR/invoke (JR/fget this :tsUtil) :jm_gc_0)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/scall 'Memory :jm_getInfo_0) this (JR/fget (JR/fget this :commonStrings) :GET))
                (java.lang.Thread/sleep 100)
                (vreset! l_image (JR/invoke this :jm_createImageFromInputStream_2 @l_key @l_inputStream))) :else (throw jt)))))
            (JR/invoke (JR/fget this :hashtable) :jm_put_2 @l_key @l_image)))
        @l_image))
(JR/signature 'ImageCache :jm_getWithKey_1 "Ljava/lang/Object;" 'jm_getWithKey_1)

    
(defn jm_getIndex_1 [this p_key]
  (let [ l_key (volatile! p_key) l_gdResources (volatile! nil) l_resourceStringArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_gdResources (JR/scall 'GDResources :jm_getInstance_0))
        (vreset! l_resourceStringArray (JR/fget @l_gdResources :resourceStringArray))
        (vreset! l_size (JR/alen @l_resourceStringArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (JR/eq (JR/aget* @l_resourceStringArray @l_index) @l_key)
                (do
                (JR/jreturn @l_index)))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "unable to find key: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_key))) this (JR/fget (JR/fget this :commonStrings) :RUN))
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException)))))
(JR/signature 'ImageCache :jm_getIndex_1 "Ljava/lang/Object;" 'jm_getIndex_1)

    
(defn jm_createImageFromInputStream_2 [this p_key p_inputStream]
  (let [ l_key (volatile! p_key) l_inputStream (volatile! p_inputStream) l_gdLazyResources (volatile! nil) l_resourceStringArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_image (volatile! nil)](JR/method
        (vreset! l_gdLazyResources (JR/scall 'GDLazyResources :jm_getInstance_0))
        (vreset! l_resourceStringArray (JR/fget @l_gdLazyResources :requiredResourcesBeforeLoadingArray))
        (vreset! l_size (JR/alen @l_resourceStringArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (JR/eq @l_key (JR/aget* @l_resourceStringArray @l_index))
                (do
                (JR/jreturn (JR/invoke this :jm_creatImage_1 @l_key))))))
        (JR/invoke this :jm_runTask_0)
        (vreset! l_index (JR/invoke this :jm_getIndex_1 @l_key))
        (vreset! l_width (JR/aget* (JR/fget @l_gdLazyResources :imageResourceWidthArray) @l_index))
        (vreset! l_height (JR/aget* (JR/fget @l_gdLazyResources :imageResourceHeightArray) @l_index))
        (vreset! l_image (JR/invoke this :jm_createImageLater_3 @l_key @l_width @l_height))
        (JR/locking (JR/fget this :lock)
            (JR/invoke (JR/fget this :loadList) :jm_add_1 @l_image))
        @l_image)))
(JR/signature 'ImageCache :jm_createImageFromInputStream_2 "Ljava/lang/Object;Ljava/io/InputStream;" 'jm_createImageFromInputStream_2)

    
(defn jm_createImageLater_3 [this p_key p_width p_height]
  (let [ l_key (volatile! p_key) l_width (volatile! p_width) l_height (volatile! p_height)]
        (JR/scall 'Image :jm_createImageLater_3 @l_key @l_width @l_height)))
(JR/signature 'ImageCache :jm_createImageLater_3 "Ljava/lang/String;II" 'jm_createImageLater_3)

    
(defn jm_getAssociated_1 [this p_lazyImageRotationAnimation]
  (let [ l_lazyImageRotationAnimation (volatile! p_lazyImageRotationAnimation) l_list (volatile! nil) l_lazyImageRotationAnimation2 (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_size2 (volatile! nil)]
        (vreset! l_list (BasicArrayListD/jnew_0))
        (JR/locking (JR/fget this :lock)
            (vreset! l_lazyImageRotationAnimation2 nil)
            (vreset! l_size (JR/invoke (JR/fget this :loadAfterList) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_lazyImageRotationAnimation2 (JR/invoke (JR/fget this :loadAfterList) :jm_get_1 @l_index))
                (if (== (JR/fget @l_lazyImageRotationAnimation2 :instanceId) (JR/fget @l_lazyImageRotationAnimation :instanceId))
                    (do
                    (JR/invoke @l_list :jm_add_1 @l_lazyImageRotationAnimation2)))))
            (vreset! l_size2 (JR/invoke @l_list :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size2) (do (JR/vinc l_index 1 :int false))
                (JR/invoke (JR/fget this :loadAfterList) :jm_remove_1 (JR/invoke @l_list :jm_get_1 @l_index)))))
        @l_list))
(JR/signature 'ImageCache :jm_getAssociated_1 "Lorg/allbinary/animation/image/LazyImageRotationAnimation;" 'jm_getAssociated_1)

    
(defn jm_add_1 [this p_lazyImageRotationAnimation]
  (let [ l_lazyImageRotationAnimation (volatile! p_lazyImageRotationAnimation)]
        (JR/locking (JR/fget this :lock)
            (JR/invoke (JR/fget this :loadAfterList) :jm_add_1 @l_lazyImageRotationAnimation))))
(JR/signature 'ImageCache :jm_add_1 "Lorg/allbinary/animation/image/LazyImageRotationAnimation;" 'jm_add_1)

    
(defn jm_insertFirst_1 [this p_lazyImageRotationAnimation]
  (let [ l_lazyImageRotationAnimation (volatile! p_lazyImageRotationAnimation)]
        (if (JR/invoke (JR/fget this :loadNowList) :jm_contains_1 @l_lazyImageRotationAnimation)
            (do
            nil)
            (do
            (JR/locking (JR/fget this :lock)
                (JR/invoke (JR/fget this :loadNowList) :jm_add_1 @l_lazyImageRotationAnimation)
                (JR/invoke (JR/fget this :loadAfterList) :jm_remove_1 @l_lazyImageRotationAnimation))))
        (JR/invoke this :jm_runTask_0)))
(JR/signature 'ImageCache :jm_insertFirst_1 "Lorg/allbinary/animation/image/LazyImageRotationAnimation;" 'jm_insertFirst_1)

    
(defn jm_progressEnded_0 [this]
  (let []
        (JR/fset this :progressEnded true)))

    
(defn jm_runTask_0 [this]
  (let []
        (JR/invoke (JR/fget this :processor) :jm_process_0)))

    
(defn jm_initProgress_0 [this]
  (let []
        (if (JR/fget this :firstTime)
            (do
            (JR/fset this :firstTime false)))))

    
(defn jm_isLazy_0 [this]
  (let []
        true))


(ns ImageCache_NotHTMLProcessor (:require-macros [JR]))

(JR/register 'ImageCache_NotHTMLProcessor 'Processor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (Processor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'ImageCache_NotHTMLProcessor)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_process_0 [this]
  (let []
            (JR/invoke (JR/fget this :concurrentImageLoadingProcessor) :jm_runTask_0)))


(ns ImageCache_NotHTMLEndProcessor (:require-macros [JR]))

(JR/register 'ImageCache_NotHTMLEndProcessor 'Processor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (Processor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'ImageCache_NotHTMLEndProcessor)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_process_0 [this]
  (let [ l_progressCanvas (volatile! nil)]
            (vreset! l_progressCanvas (JR/scall 'ProgressCanvasFactory :jm_getInstance_0))
            (JR/invoke @l_progressCanvas :jm_endIfPaintedSinceStart_0)))


(ns ImageCache_HTMLEndProcessor (:require-macros [JR]))

(JR/register 'ImageCache_HTMLEndProcessor 'Processor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (Processor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'ImageCache_HTMLEndProcessor)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_process_0 [this]
  (let [ l_size (volatile! nil) l_progressCanvas (volatile! nil)]
            (vreset! l_size (JR/fget (JR/fget this :gdResources) :currentLayoutRequiredTotal))
            (if (== @l_size 0)
                (do
                (vreset! l_progressCanvas (JR/scall 'ProgressCanvasFactory :jm_getInstance_0))
                (JR/invoke @l_progressCanvas :jm_endIfPaintedSinceStart_0))
                (if (> (JR/fget this :totalLoaded) (JR/idiv @l_size 12))
                (do
                (vreset! l_progressCanvas (JR/scall 'ProgressCanvasFactory :jm_getInstance_0))
                (JR/invoke @l_progressCanvas :jm_endIfPaintedSinceStart_0)
                (JR/fset this :endProcessor (ImageCache_NotHTMLEndProcessor/jnew_0 this)))))))


(ns ImageCache_FirstProcessor (:require-macros [JR]))

(JR/register 'ImageCache_FirstProcessor 'Processor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (Processor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'ImageCache_FirstProcessor)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_process_0 [this]
  (let []
            (JR/invoke (JR/enclosing this 'ImageCache) :jm_firstProcess_0)))



