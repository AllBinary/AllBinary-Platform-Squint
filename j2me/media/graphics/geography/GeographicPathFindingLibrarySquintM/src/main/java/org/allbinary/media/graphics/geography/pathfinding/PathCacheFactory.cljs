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
;; package org.allbinary.media.graphics.geography.pathfinding

(ns PathCacheFactory (:require-macros [JR]))

(JR/register 'PathCacheFactory nil '[])

(def jsv_pathFactory (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_pathFactory [] (JR/ensure-init jclinit-state jclinit) @jsv_pathFactory)
(defn jstatic_set_pathFactory [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_pathFactory v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_pathFactory (PathCacheFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :basicArrayListUtil nil)
  (JR/fdefault this :hashtable nil)
    (JR/fset this :basicArrayListUtil (JR/scall 'BasicArrayListUtil :jm_getInstance_0))
    (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PathCacheFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PathCacheFactory/jstatic_pathFactory)))

    
(defn jm_getSize_0 [this]
  (let []
        (JR/invoke (JR/fget this :hashtable) :jm_size_0)))

    
(defn jm_add_2 [this p_pathId p_list]
  (let [ l_pathId (volatile! p_pathId) l_list (volatile! p_list)]
        (JR/invoke (JR/fget this :hashtable) :jm_put_2 @l_pathId @l_list)))
(JR/signature 'PathCacheFactory :jm_add_2 "Ljava/lang/Integer;Lorg/allbinary/util/BasicArrayList;" 'jm_add_2)

    
(defn jm_remove_1 [this p_pathId]
  (let [ l_pathId (volatile! p_pathId)]
        (JR/invoke (JR/fget this :hashtable) :jm_remove_1 @l_pathId)))
(JR/signature 'PathCacheFactory :jm_remove_1 "Ljava/lang/Integer;" 'jm_remove_1)

    
(defn jm_removeAll_0 [this]
  (let []
        (JR/invoke (JR/fget this :hashtable) :jm_clear_0)
        (if (> (JR/invoke (JR/fget this :hashtable) :jm_size_0) 0)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Did not clear"))))))

    
(defn jm_getOrCreate_1 [this p_pathIdInteger]
  (let [ l_pathIdInteger (volatile! p_pathIdInteger) l_listCanBeNull (volatile! nil)]
        (vreset! l_listCanBeNull (JR/invoke (JR/fget this :hashtable) :jm_get_1 @l_pathIdInteger))
        (if (nil? @l_listCanBeNull)
            (do
            (vreset! l_listCanBeNull (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))))
        @l_listCanBeNull))
(JR/signature 'PathCacheFactory :jm_getOrCreate_1 "Ljava/lang/Integer;" 'jm_getOrCreate_1)



