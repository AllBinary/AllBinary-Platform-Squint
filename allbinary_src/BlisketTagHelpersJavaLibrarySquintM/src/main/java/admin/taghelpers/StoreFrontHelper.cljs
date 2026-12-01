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
;; package admin.taghelpers

(ns StoreFrontHelper (:require-macros [JR]))

(JR/register 'StoreFrontHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :currentLocation nil)
  (JR/fdefault this :currentHomeLocation nil)
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_storeName (volatile! nil) l_stringUtil (volatile! nil)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (vreset! l_storeName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (if (some? @l_storeName)
            (do
            (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))
            (JR/fset this :currentLocation (JR/invoke (Replace/jnew_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE) "%20") :jm_all_1 (str (JR/s (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHostName_0)) (JR/s (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHostNamePath_0)))))
            (JR/fset this :currentHomeLocation (JR/invoke (Replace/jnew_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE) "%20") :jm_all_1 (str (JR/s (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHomeHostName_0)) (JR/s (JR/invoke (JR/fget this :storeFrontInterface) :jm_getCurrentHomeHostNamePath_0))))))
            (do
            (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
            (JR/fset this :storeFrontInterface (StoreFront/jnew_0))
            (JR/fset this :currentLocation (JR/fget @l_stringUtil :EMPTY_STRING))
            (JR/fset this :currentHomeLocation (JR/fget @l_stringUtil :EMPTY_STRING)))))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'StoreFrontHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getCurrentLocation_0 [this]
  (let []
        (JR/fget this :currentLocation)))

    
(defn jm_getCurrentHomeLocation_0 [this]
  (let []
        (JR/fget this :currentHomeLocation)))



