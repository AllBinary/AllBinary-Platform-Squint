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
;; package org.allbinary.media.image

(ns ImageCompleteUtil (:require-macros [JR]))

(JR/register 'ImageCompleteUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageCompleteUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :timeDelayHelper nil)
  (JR/fdefault this :allTimeDelayHelper nil)
    (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 18000))
    (JR/fset this :allTimeDelayHelper (TimeDelayHelper/jnew_1 120000))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ImageCompleteUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageCompleteUtil/jstatic_instance)))

    
(defn jm_waitForImage_2 [this p_image p_name]
  (let [ l_image (volatile! p_image) l_name (volatile! p_name)]
        (JR/invoke (JR/fget this :timeDelayHelper) :jm_setStartTime_0)
        (JR/invoke this :jm_waitForATime_3 @l_image @l_name (JR/fget this :timeDelayHelper))))
(JR/signature 'ImageCompleteUtil :jm_waitForImage_2 "Ljavax/microedition/lcdui/Image;Ljava/lang/String;" 'jm_waitForImage_2)

    
(defn jm_isReady_3 [this p_image p_name p_timeDelayHelper]
  (let [ l_image (volatile! p_image) l_name (volatile! p_name) l_timeDelayHelper (volatile! p_timeDelayHelper) l_playnImage (volatile! nil)](JR/method
        (vreset! l_playnImage @l_image)
        (if (and (not (JR/invoke (JR/invoke @l_playnImage :jm_getImage_0) :jm_isReady_0)) (JR/eq (JR/add (JR/invoke (JR/invoke @l_playnImage :jm_getImage_0) :jm_width_0) (JR/invoke (JR/invoke @l_playnImage :jm_getImage_0) :jm_height_0)) 0))
            (do
            (if (JR/invoke @l_timeDelayHelper :jm_isTime_0)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "isReady: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: ") (JR/s @l_name))))))
            (JR/jreturn false)))
        true)))
(JR/signature 'ImageCompleteUtil :jm_isReady_3 "Ljavax/microedition/lcdui/Image;Ljava/lang/String;Lorg/allbinary/time/TimeDelayHelper;" 'jm_isReady_3)

    
(defn jm_waitForATime_3 [this p_image p_name p_timeDelayHelper]
  (let [ l_image (volatile! p_image) l_name (volatile! p_name) l_timeDelayHelper (volatile! p_timeDelayHelper) l_playnImage (volatile! nil)]
        (vreset! l_playnImage @l_image)
        (JR/jwhile false false (and (not (JR/invoke (JR/invoke @l_playnImage :jm_getImage_0) :jm_isReady_0)) (JR/eq (JR/add (JR/invoke (JR/invoke @l_playnImage :jm_getImage_0) :jm_width_0) (JR/invoke (JR/invoke @l_playnImage :jm_getImage_0) :jm_height_0)) 0))
            (if (JR/invoke @l_timeDelayHelper :jm_isTime_0)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "waitFor: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: ") (JR/s @l_name)))))))))
(JR/signature 'ImageCompleteUtil :jm_waitForATime_3 "Ljavax/microedition/lcdui/Image;Ljava/lang/String;Lorg/allbinary/time/TimeDelayHelper;" 'jm_waitForATime_3)

    
(defn jm_waitForAll_0 [this]
  (let [ l_hashtable (volatile! nil) l_objectArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :allTimeDelayHelper) :jm_setStartTime_0)
        (vreset! l_hashtable (JR/invoke (JR/scall 'GameFeatureImageCacheFactory :jm_getInstance_0) :jm_getHashtable_0))
        (vreset! l_objectArray (JR/invoke (JR/scall 'HashtableUtil :jm_getInstance_0) :jm_getKeysAsArray_1 @l_hashtable))
        (vreset! l_size (JR/alen @l_objectArray))
        (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Total: ") (JR/s @l_size)) this "waitForAll")
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke this :jm_waitForATime_3 (JR/invoke @l_hashtable :jm_get_1 (JR/aget* @l_objectArray @l_index)) (JR/aget* @l_objectArray @l_index) (JR/fget this :allTimeDelayHelper))))))



