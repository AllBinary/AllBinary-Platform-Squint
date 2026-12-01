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
;; package org.allbinary.logic.util.cache

(ns IndexedBasicArrayListCache (:require-macros [JR]))

(JR/register 'IndexedBasicArrayListCache 'BaseBasicArrayListCache '[CacheInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :size 0)
  (JR/fdefault this :index 0)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :size 0)
    (JR/fset this :index 0)
  this)

    
(defn jm_createCache_1 [p_size]
  (let [this nil l_size (volatile! p_size) l_indexedBasicArrayListCache (volatile! nil)]
        (vreset! l_indexedBasicArrayListCache (IndexedBasicArrayListCache/jnew_0))
        (JR/invoke @l_indexedBasicArrayListCache :jm_init_1 @l_size)
        @l_indexedBasicArrayListCache))

    
(defn jinit_0 [this]
  (let []
    (BaseBasicArrayListCache/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'IndexedBasicArrayListCache)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_size]
  (let [ l_size (volatile! p_size) l_index (volatile! nil)]
        (if (< (JR/fget this :size) @l_size)
            (do
            (JR/invoke (JR/fget this :list) :jm_ensureCapacity_1 @l_size)
            (do (vreset! l_index (int (JR/unchecked-subtract @l_size 1)))
                (JR/jfor false false (>= @l_index (JR/fget this :size)) (do (JR/vinc l_index -1 :int false))
                (JR/invoke this :jm_addDefault_0)))
            (JR/fset this :size @l_size)))))
(JR/signature 'IndexedBasicArrayListCache :jm_init_1 "I" 'jm_init_1)

    
(defn jm_getAt_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/aget* (JR/fget (JR/fget this :list) :objectArray) @l_index)))
(JR/signature 'IndexedBasicArrayListCache :jm_getAt_1 "I" 'jm_getAt_1)

    
(defn jm_addDefault_0 [this]
  (let []
        nil))

    
(defn jm_addObject_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/invoke (JR/fget this :list) :jm_add_1 @l_anyType)))
(JR/signature 'IndexedBasicArrayListCache :jm_addObject_1 "Ljava/lang/Object;" 'jm_addObject_1)

    
(defn jm_add_1 [this p_cacheableInterface]
  (let [ l_cacheableInterface (volatile! p_cacheableInterface)]
        (JR/invoke (JR/fget this :list) :jm_add_1 @l_cacheableInterface)))
(JR/signature 'IndexedBasicArrayListCache :jm_add_1 "Lorg/allbinary/logic/util/cache/CacheableInterface;" 'jm_add_1)

    
(defn jm_addArray_1 [this p_cacheableInterfaces]
  (let [ l_cacheableInterfaces (volatile! p_cacheableInterfaces)]
        (JR/jthrow (JR/jvm-new java.lang.Exception "No Imple"))))
(JR/signature 'IndexedBasicArrayListCache :jm_addArray_1 "[Lorg/allbinary/logic/util/cache/CacheableInterface;" 'jm_addArray_1)

    
(defn jm_clear_0 [this]
  (let []
        (JR/fset this :index 0)))



