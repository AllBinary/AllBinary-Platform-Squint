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
;; package org.allbinary.media.graphics.geography.map.platform

(ns BasicPlatormGeographicMapCellType (:require-macros [JR]))

(JR/register 'BasicPlatormGeographicMapCellType nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :types nil)
  this)

    
(defn jm_createType_1 [p_type]
  (let [this nil l_type (volatile! p_type) l_types (volatile! nil) l_basicPlatormGeographicMapCellType (volatile! nil)]
        (vreset! l_types (BasicArrayListS/jnew_1 1))
        (JR/invoke @l_types :jm_add_1 (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 @l_type))
        (vreset! l_basicPlatormGeographicMapCellType (BasicPlatormGeographicMapCellType/jnew_1 @l_types))
        @l_basicPlatormGeographicMapCellType))

    
(defn jinit_1 [this p_types]
  (let [ l_types (volatile! p_types) l_size (volatile! nil) l_typeArray (volatile! nil) l_typeAsInteger (volatile! nil) l_type (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_size (JR/invoke @l_types :jm_size_0))
        (vreset! l_typeArray (JR/anew "INT" 1 @l_size))
        (vreset! l_typeAsInteger nil)
        (vreset! l_type 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_typeAsInteger (JR/invoke @l_types :jm_get_1 @l_index))
            (vreset! l_type (JR/invoke @l_typeAsInteger :jm_intValue_0))
            (GeographicMapCellType/jnew_2 @l_type 0)
            (JR/aset* @l_typeArray @l_index @l_type)))
        (JR/fset this :types @l_typeArray))
  this)

(defn jnew_1 [p_types ]
  (let [o (JR/alloc 'BasicPlatormGeographicMapCellType)] (jinit_1 o p_types) o))

    
(defn jm_isType_1 [this p_type]
  (let [ l_type (volatile! p_type)]
        (JR/invoke this :jm_hasType_1 (JR/invoke @l_type :jm_getType_0))))
(JR/signature 'BasicPlatormGeographicMapCellType :jm_isType_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_isType_1)

    
(defn jm_hasType_1 [this p_type]
  (let [ l_type (volatile! p_type) l_size (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_size (JR/alen (JR/fget this :types)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (== (JR/aget* (JR/fget this :types) @l_index) @l_type)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'BasicPlatormGeographicMapCellType :jm_hasType_1 "I" 'jm_hasType_1)



