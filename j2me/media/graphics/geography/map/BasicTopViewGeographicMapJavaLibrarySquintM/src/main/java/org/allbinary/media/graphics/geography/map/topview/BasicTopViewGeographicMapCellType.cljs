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
;; package org.allbinary.media.graphics.geography.map.topview

(ns BasicTopViewGeographicMapCellType (:require-macros [JR]))

(JR/register 'BasicTopViewGeographicMapCellType nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :cost 0)
  (JR/fdefault this :types nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_createType_3 [p_name p_type p_cost]
  (let [this nil l_name (volatile! p_name) l_type (volatile! p_type) l_cost (volatile! p_cost) l_types (volatile! nil)]
        (vreset! l_types (BasicArrayListS/jnew_1 1))
        (JR/invoke @l_types :jm_add_1 @l_type)
        (BasicTopViewGeographicMapCellType/jnew_3 @l_name @l_types @l_cost)))

    
(defn jinit_3 [this p_name p_types p_cost]
  (let [ l_name (volatile! p_name) l_types (volatile! p_types) l_cost (volatile! p_cost) l_size (volatile! nil) l_typeArray (volatile! nil) l_typeAsInteger (volatile! nil) l_type (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_size (JR/invoke @l_types :jm_size_0))
        (vreset! l_typeArray (JR/anew "INT" 1 @l_size))
        (vreset! l_typeAsInteger nil)
        (vreset! l_type 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_typeAsInteger (JR/invoke @l_types :jm_get_1 @l_index))
            (vreset! l_type (JR/invoke @l_typeAsInteger :jm_intValue_0))
            (if (nil? (JR/aget* (JR/invoke (JR/scall 'GeographicMapCellTypeFactory :jm_getInstance_0) :jm_getGeographicMapCellTypeArray_0) @l_type))
                (do
                (RaceTrackGeographicMapCellType/jnew_4 @l_name @l_type @l_cost 0))
                (do
                nil))
            (JR/aset* @l_typeArray @l_index @l_type)))
        (JR/fset this :name @l_name)
        (JR/fset this :cost @l_cost)
        (JR/fset this :types @l_typeArray))
  this)

(defn jnew_3 [p_name p_types p_cost ]
  (let [o (JR/alloc 'BasicTopViewGeographicMapCellType)] (jinit_3 o p_name p_types p_cost) o))

    
(defn jm_isType_1 [this p_type]
  (let [ l_type (volatile! p_type)]
        (JR/invoke this :jm_hasType_1 (JR/invoke @l_type :jm_getType_0))))
(JR/signature 'BasicTopViewGeographicMapCellType :jm_isType_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_isType_1)

    
(defn jm_hasType_1 [this p_type]
  (let [ l_type (volatile! p_type) l_size (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_size (JR/alen (JR/fget this :types)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (== (JR/aget* (JR/fget this :types) @l_index) @l_type)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'BasicTopViewGeographicMapCellType :jm_hasType_1 "I" 'jm_hasType_1)

    
(defn jm_getTypes_0 [this]
  (let []
        (JR/fget this :types)))

    
(defn jm_toString_0 [this]
  (let [ l_stringMaker (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringMaker (StringMaker/jnew_0))
        (vreset! l_size (JR/alen (JR/fget this :types)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke (JR/invoke @l_stringMaker :jm_appendint_1 (JR/aget* (JR/fget this :types) @l_index)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA))))
        (JR/to-string-of @l_stringMaker)))



