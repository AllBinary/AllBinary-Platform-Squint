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
;; package org.allbinary.data.resource

;;Android
(ns ResourceUtil (:require-macros [JR]))

(JR/register 'ResourceUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ResourceUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :context nil)
  (JR/fdefault this :resources nil)
  (JR/fdefault this :hashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :context (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    (JR/fset this :resources (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    (JR/fset this :hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ResourceUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ResourceUtil)] (jinit_0 o) o))

    
(defn jm_setLoadingPaths_2 [this p_path p_ext]
  (let [ l_path (volatile! p_path) l_ext (volatile! p_ext)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :NOT_IMPLEMENTED) this "setLoadingPaths")))
(JR/signature 'ResourceUtil :jm_setLoadingPaths_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_setLoadingPaths_2)

    
(defn jm_getContext_0 [this]
  (let []
        (JR/fget this :context)))

    
(defn jm_setContextFromActivity_1 [this p_activity]
  (let [ l_activity (volatile! p_activity)]
        (JR/fset this :context @l_activity)))
(JR/signature 'ResourceUtil :jm_setContextFromActivity_1 "Landroid/app/Activity;" 'jm_setContextFromActivity_1)

    
(defn jm_setContext_1 [this p_aContext]
  (let [ l_aContext (volatile! p_aContext)]
        (JR/fset this :context @l_aContext)))
(JR/signature 'ResourceUtil :jm_setContext_1 "Landroid/content/Context;" 'jm_setContext_1)

    
(defn jm_getResourceId_1 [this p_resource]
  (let [ l_resource (volatile! p_resource) l_value (volatile! nil)]
        (vreset! l_value (JR/invoke (JR/fget this :hashMap) :jm_get_1 @l_resource))
        (if (not (JR/eq (JR/scall 'DebugFactory :jm_getInstance_0) (JR/scall 'NoDebug :jm_getInstance_0)))
            (do
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 @l_resource) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COLON)) :jm_append_1 (JR/to-string-of @l_value))) this "getResourceId")))
        @l_value))
(JR/signature 'ResourceUtil :jm_getResourceId_1 "Ljava/lang/String;" 'jm_getResourceId_1)

    
(defn jm_addResource_2 [this p_resource p_value]
  (let [ l_resource (volatile! p_resource) l_value (volatile! p_value)]
        (if (not (JR/eq (JR/scall 'DebugFactory :jm_getInstance_0) (JR/scall 'NoDebug :jm_getInstance_0)))
            (do
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 @l_resource) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COLON)) :jm_append_1 (JR/to-string-of @l_value))) this "addResource")
            (if (JR/invoke this :jm_containsDuplicate_2 @l_resource @l_value)
                (do
                (JR/scall 'ForcedLogUtil :jm_log_2 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Found Duplicate Resource: ") :jm_append_1 @l_resource)) this)))))
        (JR/invoke (JR/fget this :hashMap) :jm_put_2 @l_resource @l_value)))
(JR/signature 'ResourceUtil :jm_addResource_2 "Ljava/lang/String;Ljava/lang/Integer;" 'jm_addResource_2)

    
(defn jm_containsDuplicate_2 [this p_resource p_value]
  (let [ l_resource (volatile! p_resource) l_value (volatile! p_value) l_objectArray (volatile! nil) l_integer (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_objectArray (JR/invoke (JR/scall 'HashtableUtil :jm_getInstance_0) :jm_getKeysAsArray_1 (JR/fget this :hashMap)))
        (do (vreset! l_index (JR/alen @l_objectArray))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_integer (JR/invoke (JR/fget this :hashMap) :jm_get_1 (JR/aget* @l_objectArray @l_index)))
            (if (not (JR/eq @l_resource (JR/aget* @l_objectArray @l_index)))
                (do
                (if (not (JR/eq @l_value @l_integer))
                    (do
                    (if (== (JR/invoke @l_value :jm_intValue_0) (JR/invoke @l_integer :jm_intValue_0))
                        (do
                        (JR/jreturn true)))))))))
        false)))
(JR/signature 'ResourceUtil :jm_containsDuplicate_2 "Ljava/lang/String;Ljava/lang/Integer;" 'jm_containsDuplicate_2)

    
(defn jm_setResources_1 [this p_resources]
  (let [ l_resources (volatile! p_resources)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Resource Loader: ") :jm_append_1 (JR/class-name @l_resources))) this "setResources")
        (JR/fset this :resources @l_resources)))
(JR/signature 'ResourceUtil :jm_setResources_1 "Landroid/content/res/Resources;" 'jm_setResources_1)

    
(defn jm_getResourceAsStream_1 [this p_resource]
  (let [ l_resource (volatile! p_resource) l_integer (volatile! nil) l_id (volatile! nil) l_resources (volatile! nil) l_inputStream (volatile! nil)](JR/method
        (vreset! l_integer (JR/invoke (JR/fget this :hashMap) :jm_get_1 @l_resource))
        (vreset! l_id (JR/invoke @l_integer :jm_intValue_0))
        (vreset! l_resources (JR/fget this :resources))
        (vreset! l_inputStream (JR/invoke @l_resources :jm_openRawResource_1 @l_id))
        (if (some? @l_inputStream)
            (do
            (JR/jreturn @l_inputStream)))
        @l_inputStream)))
(JR/signature 'ResourceUtil :jm_getResourceAsStream_1 "Ljava/lang/String;" 'jm_getResourceAsStream_1)



