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

(ns MultipartRequestParamForwardHelper (:require-macros [JR]))

(JR/register 'MultipartRequestParamForwardHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :pageContext nil)
  (JR/fdefault this :requestMapInterface nil)
  (JR/fdefault this :page nil)
  (JR/fdefault this :command nil)
  (JR/fdefault this :paramVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_5 [this p_parentHelperTag p_page p_command p_paramVector p_pageContext]
  (let [ l_parentHelperTag (volatile! p_parentHelperTag) l_page (volatile! p_page) l_command (volatile! p_command) l_paramVector (volatile! p_paramVector) l_pageContext (volatile! p_pageContext)]
    nil (jinitfields this)
        (JR/fset this :pageContext @l_pageContext)
        (JR/fset this :page @l_page)
        (JR/fset this :command @l_command)
        (JR/fset this :paramVector @l_paramVector)
        (JR/fset this :requestMapInterface (JR/invoke (JR/scall 'InventoryItemViewParentTagHelper :jm_getInstance_0) :jm_getRequestMapInterface_1 @l_parentHelperTag)))
  this)

(defn jnew_5 [p_parentHelperTag p_page p_command p_paramVector p_pageContext ]
  (let [o (JR/alloc 'MultipartRequestParamForwardHelper)] (jinit_5 o p_parentHelperTag p_page p_command p_paramVector p_pageContext) o))

    
(defn jm_forward_0 [this]
  (let [ l_params (volatile! nil) l_stringBuffer (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke this :jm_shouldForward_0)
                (do
                (vreset! l_params (JR/invoke this :jm_getParams_0))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :page))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_params)
                (JR/invoke (JR/fget this :pageContext) :jm_forward_1 (JR/to-string-of @l_stringBuffer)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "forward()" @l_e)))) :else (throw jt)))))))

    
(defn jm_getParams_0 [this]
  (let [ l_commonSeps (volatile! nil) l_AMP (volatile! nil) l_QUESTION (volatile! nil) l_EQUALS (volatile! nil) l_hashMap (volatile! nil) l_stringBuffer (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_index (volatile! nil)]
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_AMP (JR/fget @l_commonSeps :AMPERSAND))
        (vreset! l_QUESTION (JR/fget @l_commonSeps :QUESTION))
        (vreset! l_EQUALS (JR/fget @l_commonSeps :EQUALS))
        (vreset! l_hashMap (JR/invoke (JR/fget this :requestMapInterface) :jm_getRequestHashMap_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_size (JR/invoke (JR/fget this :paramVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_key (JR/invoke (JR/fget this :paramVector) :jm_get_1 @l_index))
            (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 @l_key))
            (if (not (== @l_index 0))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 @l_AMP))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 @l_QUESTION)))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
            (JR/invoke @l_stringBuffer :jm_append_1 @l_EQUALS)
            (JR/invoke @l_stringBuffer :jm_append_1 @l_value)))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_shouldForward_0 [this]
  (let [ l_hashMap (volatile! nil) l_requestCommand (volatile! nil)](JR/method
        (vreset! l_hashMap (JR/invoke (JR/fget this :requestMapInterface) :jm_getRequestHashMap_0))
        (vreset! l_requestCommand (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'GLOBALS2 "ADMINCOMMAND")))
        (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :command)) (and (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_requestCommand)) (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 @l_requestCommand) 0)))
            (do
            (JR/jreturn true)))
        false)))



