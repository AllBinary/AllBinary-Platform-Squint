;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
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
;; package org.allbinary.game.layer.geological.resources

(ns GeologicalGameResources (:require-macros [JR]))

(JR/register 'GeologicalGameResources 'BasicGameResources '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (GeologicalGameResources/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (GeologicalGameResources/jstatic_set_instance (GeologicalGameResources/jnew_0))))
        (GeologicalGameResources/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_ROOT (volatile! nil) l_SMALL (volatile! nil) l_MEDIUM (volatile! nil) l_SIZE_FOUR (volatile! nil) l_SIZE_FIVE (volatile! nil) l_SIZE_SIX (volatile! nil) l_SIZE (volatile! nil)]
    (BasicGameResources/jinit_0 this) (jinitfields this)
        (vreset! l_ROOT "/resource")
        (vreset! l_SMALL "_20_by_20.png")
        (vreset! l_MEDIUM @l_SMALL)
        (vreset! l_SIZE_FOUR @l_SMALL)
        (vreset! l_SIZE_FIVE @l_SMALL)
        (vreset! l_SIZE_SIX @l_SMALL)
        (vreset! l_SIZE (JR/afrom "String" 1 [@l_SMALL @l_MEDIUM @l_SIZE_FOUR @l_SIZE_FIVE @l_SIZE_SIX]))
        (JR/invoke-super 'BasicGameResources this :jm_init_2 @l_ROOT @l_SIZE))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GeologicalGameResources)] (jinit_0 o) o))

    
(defn jm_append_2 [this p_ROOT p_sizeString]
  (let [ l_ROOT (volatile! p_ROOT) l_sizeString (volatile! p_sizeString)]
        (JR/invoke-super 'BasicGameResources this :jm_append_2 @l_ROOT @l_sizeString)))
(JR/signature 'GeologicalGameResources :jm_append_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_append_2)

    
(defn jm_getString_0 [this]
  (let []
        (if (JR/scall 'AndroidUtil :jm_isAndroid_0)
            (do
            (JR/invoke (JR/scall 'GameGraphicsResourceUtil :jm_getInstance_0) :jm_getStringForFeature_1 (JR/fget (JR/scall 'GraphicsFeatureFactory :jm_getInstance_0) :SPRITE_QUARTER_ROTATION_GRAPHICS)))
            (do
            (JR/invoke-super 'BasicGameResources this :jm_getString_0)))))



