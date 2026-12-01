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
  (JR/fdefault this :ISREADY nil)
  (JR/fdefault this :COMPLETE nil)
    (JR/fset this :ISREADY "isReady")
    (JR/fset this :COMPLETE "Image loading complete for: ")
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
        nil))
(JR/signature 'ImageCompleteUtil :jm_waitForImage_2 "Ljavax/microedition/lcdui/Image;Ljava/lang/String;" 'jm_waitForImage_2)

    
(defn jm_isReady_3 [this p_image p_name p_timeDelayHelper]
  (let [ l_image (volatile! p_image) l_name (volatile! p_name) l_timeDelayHelper (volatile! p_timeDelayHelper) l_playnImage (volatile! nil) l_playnCoreImage (volatile! nil) l_commonStrings (volatile! nil)](JR/method
        (vreset! l_playnImage @l_image)
        (vreset! l_playnCoreImage (JR/invoke @l_playnImage :jm_getImage_0))
        (if (or (not (JR/invoke @l_playnCoreImage :jm_isReady_0)) (<= (JR/add (JR/invoke @l_playnCoreImage :jm_width_0) (JR/invoke @l_playnCoreImage :jm_height_0)) 0))
            (do
            (JR/invoke this :jm_handleTimeout_1 @l_name)
            (JR/jreturn false)))
        (if (not (JR/invoke @l_image :jm_isReady_0))
            (do
            (JR/invoke @l_image :jm_init_1 (JR/invoke @l_image :jm_getImage_0))
            (if (not (JR/invoke @l_image :jm_isReady_0))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Waiting for Not Ready Image: ") (JR/s (JR/invoke @l_image :jm_getName_0))) this (JR/fget this :ISREADY))))))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget this :COMPLETE)) (JR/s (JR/invoke @l_image :jm_getName_0))) this (JR/fget @l_commonStrings :SUCCESS))
        true)))
(JR/signature 'ImageCompleteUtil :jm_isReady_3 "Ljavax/microedition/lcdui/Image;Ljava/lang/String;Lorg/allbinary/time/TimeDelayHelper;" 'jm_isReady_3)

    
(defn jm_handleTimeout_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        nil))
(JR/signature 'ImageCompleteUtil :jm_handleTimeout_1 "Ljava/lang/String;" 'jm_handleTimeout_1)

    
(defn jm_waitForAll_0 [this]
  (let []
        nil))



