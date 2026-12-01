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
;; package org.allbinary.business.context.modules.storefront

(ns StoreFront (:require-macros [JR]))

(JR/register 'StoreFront nil '[StoreFrontInterface])

(def jsv_RESOURCES (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_RESOURCES [] (JR/ensure-init jclinit-state jclinit) @jsv_RESOURCES)
(defn jstatic_set_RESOURCES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_RESOURCES v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_RESOURCES (str (JR/s " Resources") (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :directory nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :abPathUtil nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :basketName nil)
  (JR/fdefault this :homeHostName nil)
  (JR/fdefault this :homeHostNamePath nil)
  (JR/fdefault this :hostName nil)
  (JR/fdefault this :hostNamePath nil)
  (JR/fdefault this :testHomeHostName nil)
  (JR/fdefault this :testHomeHostNamePath nil)
  (JR/fdefault this :testHostName nil)
  (JR/fdefault this :testHostNamePath nil)
  (JR/fdefault this :imagePath nil)
  (JR/fdefault this :staticPath nil)
  (JR/fdefault this :categoryPath nil)
  (JR/fdefault this :inventoryControl nil)
  (JR/fdefault this :contextConfigurationInterface nil)
  (JR/fdefault this :subStores nil)
  (JR/fdefault this :tagLocation nil)
  (JR/fdefault this :packageLocation nil)
  (JR/fdefault this :ftp nil)
  (JR/fdefault this :ftpPath nil)
  (JR/fdefault this :ftpUserName nil)
  (JR/fdefault this :ftpPassword nil)
  (JR/fdefault this :testFtp nil)
  (JR/fdefault this :testFtpPath nil)
  (JR/fdefault this :testFtpUserName nil)
  (JR/fdefault this :testFtpPassword nil)
  (JR/fdefault this :timeCreated nil)
  (JR/fdefault this :lastModified nil)
  (JR/fdefault this :MINCHAR 0)
  (JR/fdefault this :MINSTORENAMELENGTH 0)
  (JR/fdefault this :MAXCHAR 0)
  (JR/fdefault this :EMPTY_STRING nil)
  (JR/fdefault this :ONE_EMPTY_STRING_ARRAY nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :abPathUtil (JR/scall 'AbPathUtil :jm_getInstance_0))
    (JR/fset this :name (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :basketName (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :homeHostName (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :homeHostNamePath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :hostName (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :hostNamePath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :testHomeHostName (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :testHomeHostNamePath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :testHostName (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :testHostNamePath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :imagePath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :staticPath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :categoryPath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :inventoryControl (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :subStores (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :tagLocation (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :packageLocation (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :ftp (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :ftpPath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :ftpUserName (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :ftpPassword (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :testFtp (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :testFtpPath (JR/fget (JR/fget this :abPathUtil) :NO_ABPATH))
    (JR/fset this :testFtpUserName (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :testFtpPassword (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :timeCreated (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :lastModified (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :MINCHAR 0)
    (JR/fset this :MINSTORENAMELENGTH 1)
    (JR/fset this :MAXCHAR 255)
    (JR/fset this :EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :ONE_EMPTY_STRING_ARRAY (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :ONE_EMPTY_STRING_ARRAY))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :contextConfigurationInterface (ContextConfiguration/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StoreFront)] (jinit_0 o) o))

    
(defn jinit_1_oLjavax_servlet_http_HttpServletRequest_ [this p_request]
  (let [ l_request (volatile! p_request)]
    nil (jinitfields this)
        (JR/invoke this :jm_getFormData_1 (JR/invoke (RequestParams/jnew_1 @l_request) :jm_toHashMap_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "TWB- needs update for adding and updating context configuration - currently defaults to admin context config" this "StoreFront")))
        (JR/invoke this :jm_setContextConfigurationInterface_1 (JR/invoke (JR/scall 'ContextConfigurationInterfaceFactory :jm_getInstance_0) :jm_getInstance_1 "Admin")))
  this)

(declare jinit_1_oLjavax_servlet_http_HttpServletRequest_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljavax/servlet/http/HttpServletRequest;" jinit_1_oLjavax_servlet_http_HttpServletRequest_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_request ]
  (let [o (JR/alloc 'StoreFront)] (jinit_1 o p_request) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_domDocumentString (volatile! nil) l_document (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke this :jm_getFormData_1 @l_hashMap)
        (vreset! l_domDocumentString (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :CONFIGURATION)))
        (if (nil? @l_domDocumentString)
            (do
            (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_domDocumentString))
            (JR/invoke this :jm_setContextConfigurationInterface_1 (JR/invoke (JR/scall 'ContextConfigurationInterfaceFactory :jm_getInstance_0) :jm_getInstance_1 @l_document)))))
  this)

    
(defn jm_isColumn_1 [this p_columnName]
  (let [ l_columnName (volatile! p_columnName)]
        (if (or (== (JR/invoke @l_columnName :jm_compareTo_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) 0) (== (JR/invoke @l_columnName :jm_compareTo_1 (JR/sget 'UserData "MAINEMAIL")) 0))
            (do
            true)
            (do
            false))))
(JR/signature 'StoreFront :jm_isColumn_1 "Ljava/lang/String;" 'jm_isColumn_1)

    
(defn jm_createPath_2 [this p_key p_hashMap]
  (let [ l_key (volatile! p_key) l_hashMap (volatile! p_hashMap)]
        (AbPath/jnew_2 (JR/invoke this :jm_create_3 (JR/fget this :EMPTY_STRING) @l_key @l_hashMap) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
(JR/signature 'StoreFront :jm_createPath_2 "Ljava/lang/String;Ljava/util/HashMap;" 'jm_createPath_2)

    
(defn jm_createPath_3 [this p_append p_key p_hashMap]
  (let [ l_append (volatile! p_append) l_key (volatile! p_key) l_hashMap (volatile! p_hashMap)]
        (AbPath/jnew_2 (JR/invoke this :jm_create_3 @l_append @l_key @l_hashMap) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
(JR/signature 'StoreFront :jm_createPath_3 "Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;" 'jm_createPath_3)

    
(defn jm_get_2 [this p_key p_hashMap]
  (let [ l_key (volatile! p_key) l_hashMap (volatile! p_hashMap)]
        (JR/invoke this :jm_create_3 (JR/fget this :EMPTY_STRING) @l_key @l_hashMap)))
(JR/signature 'StoreFront :jm_get_2 "Ljava/lang/String;Ljava/util/HashMap;" 'jm_get_2)

    
(defn jm_create_3 [this p_append p_key p_hashMap]
  (let [ l_append (volatile! p_append) l_key (volatile! p_key) l_hashMap (volatile! p_hashMap) l_path (volatile! nil)]
        (vreset! l_path (JR/invoke @l_hashMap :jm_get_1 @l_key))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_path)
            (do
            (JR/fget this :EMPTY_STRING))
            (do
            (if (JR/invoke this :jm_isColumn_1 @l_path)
                (do
                (str (JR/s (JR/invoke @l_hashMap :jm_get_1 @l_path)) (JR/s @l_append)))
                (do
                @l_path))))))
(JR/signature 'StoreFront :jm_create_3 "Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;" 'jm_create_3)

    
(defn jm_getFormData_1 [this p_storeHashMap]
  (let [ l_storeHashMap (volatile! p_storeHashMap) l_storeFrontData (volatile! nil)]
        (vreset! l_storeFrontData (JR/scall 'StoreFrontData :jm_getInstance_0))
        (JR/fset this :name (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :NAME)))
        (JR/fset this :basketName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :NAME)))
        (JR/fset this :homeHostName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :HOMEHOSTNAME)))
        (JR/fset this :homeHostNamePath (JR/invoke this :jm_createPath_2 (JR/fget @l_storeFrontData :HOMEHOSTNAMEPATH) @l_storeHashMap))
        (JR/fset this :hostName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :HOSTNAME)))
        (JR/fset this :hostNamePath (JR/invoke this :jm_createPath_2 (JR/fget @l_storeFrontData :HOSTNAMEPATH) @l_storeHashMap))
        (JR/fset this :testHomeHostName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTHOMEHOSTNAME)))
        (JR/fset this :testHomeHostNamePath (JR/invoke this :jm_createPath_2 (JR/fget @l_storeFrontData :TESTHOMEHOSTNAMEPATH) @l_storeHashMap))
        (JR/fset this :testHostName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTHOSTNAME)))
        (JR/fset this :testHostNamePath (JR/invoke this :jm_createPath_2 (JR/fget @l_storeFrontData :TESTHOSTNAMEPATH) @l_storeHashMap))
        (JR/fset this :imagePath (JR/invoke this :jm_createPath_3 (StoreFront/jstatic_RESOURCES) (JR/fget @l_storeFrontData :IMAGEPATH) @l_storeHashMap))
        (JR/fset this :staticPath (JR/invoke this :jm_createPath_3 (str (JR/s " Products") (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))) (JR/fget @l_storeFrontData :STATICPATH) @l_storeHashMap))
        (JR/fset this :categoryPath (JR/invoke this :jm_createPath_3 (StoreFront/jstatic_RESOURCES) (JR/fget @l_storeFrontData :CATEGORYPATH) @l_storeHashMap))
        (JR/fset this :inventoryControl (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :INVENTORYCONTROL)))
        (JR/fset this :subStores (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :SUBSTORES)))
        (JR/fset this :tagLocation (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TAGLOCATION)))
        (JR/fset this :packageLocation (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :PACKAGELOCATION)))
        (JR/fset this :ftp (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :FTP)))
        (JR/fset this :ftpPath (JR/invoke this :jm_createPath_2 (JR/fget @l_storeFrontData :FTPPATH) @l_storeHashMap))
        (JR/fset this :ftpUserName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :FTPUSERNAME)))
        (JR/fset this :ftpPassword (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :FTPPASSWORD)))
        (JR/fset this :testFtp (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTFTP)))
        (JR/fset this :testFtpPath (JR/invoke this :jm_createPath_2 (JR/fget @l_storeFrontData :TESTFTPPATH) @l_storeHashMap))
        (JR/fset this :testFtpUserName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTFTPUSERNAME)))
        (JR/fset this :testFtpPassword (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTFTPPASSWORD)))
        (JR/fset this :timeCreated (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)))
        (JR/fset this :lastModified (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)))))
(JR/signature 'StoreFront :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
(defn jm_isNameValid_0 [this]
  (let [ l_isEscapedCharactersContained (volatile! nil) l_storeNameEscaped (volatile! nil) l_stringValidationUtil (volatile! nil) l_isSpacesContained (volatile! nil) l_hashMap (volatile! nil)](JR/method
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 (JR/fget this :name) (JR/fget this :MINSTORENAMELENGTH) (JR/fget this :MAXCHAR)))
            (do
            (JR/jreturn false))
            (do
            (vreset! l_isEscapedCharactersContained false)
            (vreset! l_storeNameEscaped (JR/scall 'StringEscapeUtils :jm_escapeHtml3_1 (JR/fget this :name)))
            (if (not (== (JR/invoke (JR/fget this :name) :jm_compareTo_1 @l_storeNameEscaped) 0))
                (do
                (vreset! l_isEscapedCharactersContained true)))
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (vreset! l_isSpacesContained false)
            (if (JR/invoke @l_stringValidationUtil :jm_containsSpaces_1 (JR/fget this :name))
                (do
                (vreset! l_isSpacesContained true)))
            (if (or @l_isSpacesContained @l_isEscapedCharactersContained)
                (do
                (vreset! l_hashMap (JR/scall 'SpecialCharacterUtil :jm_getHashMap_0))
                (JR/invoke @l_hashMap :jm_put_2 (JR/afrom "String" 1 [(JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)]) (JR/fget this :ONE_EMPTY_STRING_ARRAY))
                (JR/fset this :name (JR/invoke (Replace/jnew_1 @l_hashMap) :jm_all_1 (JR/fget this :name)))))))
        true)))

    
(defn jm_isValid_0 [this]
  (let [ l_valid (volatile! nil) l_stringValidationUtil (volatile! nil)]
        (vreset! l_valid true)
        (vreset! l_valid (JR/invoke this :jm_isNameValid_0))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :basketName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :homeHostName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :homeHostNamePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :hostName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :hostNamePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testHomeHostName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :testHomeHostNamePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testHostName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :testHostNamePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :imagePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :staticPath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :categoryPath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :inventoryControl) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :subStores) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :tagLocation) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :packageLocation) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :ftp) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :ftpPath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :ftpUserName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :ftpPassword) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testFtp) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :testFtpPath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testFtpUserName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testFtpPassword) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_valid false)))
        (if (= (JR/invoke @l_valid :jm_booleanValue_0) true)
            (do
            true)
            (do
            false))))

    
(defn jm_nameValidationInfo_0 [this]
  (let [ l_stringValidationUtil (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :name) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Name is invalid. Must be < ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :MAXCHAR))
            (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters.<br>")
            (JR/jreturn (JR/to-string-of @l_stringBuffer))))
        (JR/fget this :EMPTY_STRING))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringValidationUtil (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_nameValidationInfo_0))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :basketName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Basket name is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :MAXCHAR))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters.<br>")))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :homeHostName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Home host name is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :MAXCHAR))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters.<br>")))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :homeHostNamePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Home host name path is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :MAXCHAR))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters.<br>")))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :hostName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Host name is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :MAXCHAR))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters.<br>")))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :hostNamePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Host name path is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :MAXCHAR))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters.<br>")))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testHomeHostName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Test home host name is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :testHomeHostNamePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Test home host name path is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testHostName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Test host name is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :testHostNamePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Test host name path is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :imagePath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Image path is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :staticPath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Static path is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/to-string-of (JR/fget this :categoryPath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Category path is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :inventoryControl) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Inventory control is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :subStores) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Sub stores is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :tagLocation) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Tag location is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :packageLocation) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Package location is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :ftp) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Ftp is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :ftpPath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Ftp path is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :ftpUserName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Ftp username is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :ftpPassword) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Ftp password is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testFtp) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Test ftp is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/to-string-of (JR/fget this :testFtpPath)) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Test ftp Path is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testFtpUserName) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Test ftp username is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :testFtpPassword) (JR/fget this :MINCHAR) (JR/fget this :MAXCHAR)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Test ftp password is invalid. Must be < ") (JR/s (JR/fget this :MAXCHAR)))) (JR/s " and > 0 characters.<br>")))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_getTestHtmlPath_0 [this]
  (let []
        (JR/add (JR/scall 'URLGLOBALS :jm_getTestHtmlPath_0) (JR/invoke this :jm_getCurrentHostNamePath_0))))

    
(defn jm_getCurrentHostName_0 [this]
  (let [ l_location (volatile! nil)]
        (vreset! l_location (JR/fget this :EMPTY_STRING))
        (if (JR/scall 'URLGLOBALS :jm_isTestingMode_0)
            (do
            (vreset! l_location (JR/invoke this :jm_getTestHostName_0)))
            (do
            (vreset! l_location (JR/invoke this :jm_getHostName_0))))
        @l_location))

    
(defn jm_getCurrentHostNamePath_0 [this]
  (let [ l_location (volatile! nil)]
        (vreset! l_location (JR/fget this :EMPTY_STRING))
        (if (JR/scall 'URLGLOBALS :jm_isTestingMode_0)
            (do
            (vreset! l_location (JR/invoke this :jm_getTestHostNamePath_0)))
            (do
            (vreset! l_location (JR/invoke this :jm_getHostNamePath_0))))
        @l_location))

    
(defn jm_getCurrentHomeHostName_0 [this]
  (let [ l_location (volatile! nil)]
        (vreset! l_location (JR/fget this :EMPTY_STRING))
        (if (JR/scall 'URLGLOBALS :jm_isTestingMode_0)
            (do
            (vreset! l_location (JR/invoke this :jm_getTestHomeHostName_0)))
            (do
            (vreset! l_location (JR/invoke this :jm_getHomeHostName_0))))
        @l_location))

    
(defn jm_getCurrentHomeHostNamePath_0 [this]
  (let [ l_location (volatile! nil)]
        (vreset! l_location (JR/fget this :EMPTY_STRING))
        (if (JR/scall 'URLGLOBALS :jm_isTestingMode_0)
            (do
            (vreset! l_location (JR/invoke this :jm_getTestHomeHostNamePath_0)))
            (do
            (vreset! l_location (JR/invoke this :jm_getHomeHostNamePath_0))))
        @l_location))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getBasketName_0 [this]
  (let []
        (JR/fget this :basketName)))

    
(defn jm_getHomeHostName_0 [this]
  (let []
        (JR/fget this :homeHostName)))

    
(defn jm_getHomeHostNamePath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :homeHostNamePath))))

    
(defn jm_getHostName_0 [this]
  (let []
        (JR/fget this :hostName)))

    
(defn jm_getHostNamePath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :hostNamePath))))

    
(defn jm_getTestHomeHostName_0 [this]
  (let []
        (JR/fget this :testHomeHostName)))

    
(defn jm_getTestHomeHostNamePath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :testHomeHostNamePath))))

    
(defn jm_getTestHostName_0 [this]
  (let []
        (JR/fget this :testHostName)))

    
(defn jm_getTestHostNamePath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :testHostNamePath))))

    
(defn jm_getStaticPath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :staticPath))))

    
(defn jm_getCategoryPath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :categoryPath))))

    
(defn jm_getInventoryControl_0 [this]
  (let []
        (JR/fget this :inventoryControl)))

    
(defn jm_getSubStores_0 [this]
  (let [ l_tokenizer (volatile! nil) l_subStoreVector (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_tokenizer (Tokenizer/jnew_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SEMICOLON)))
            (vreset! l_subStoreVector (JR/invoke @l_tokenizer :jm_getTokensFromString_2 (JR/fget this :subStores) (BasicArrayListD/jnew_0)))
            (JR/jreturn @l_subStoreVector))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_getTagLocation_0 [this]
  (let []
        (JR/fget this :tagLocation)))

    
(defn jm_getPackageLocation_0 [this]
  (let []
        (JR/fget this :packageLocation)))

    
(defn jm_getFtp_0 [this]
  (let []
        (JR/fget this :ftp)))

    
(defn jm_getFtpUserName_0 [this]
  (let []
        (JR/fget this :ftpUserName)))

    
(defn jm_getFtpPassword_0 [this]
  (let []
        (JR/fget this :ftpPassword)))

    
(defn jm_getTestFtp_0 [this]
  (let []
        (JR/fget this :testFtp)))

    
(defn jm_getTestFtpUserName_0 [this]
  (let []
        (JR/fget this :testFtpUserName)))

    
(defn jm_getTestFtpPassword_0 [this]
  (let []
        (JR/fget this :testFtpPassword)))

    
(defn jm_getFtpPath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :ftpPath))))

    
(defn jm_getTestFtpPath_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :testFtpPath))))

    
(defn jm_getTimeCreated_0 [this]
  (let []
        (JR/fget this :timeCreated)))

    
(defn jm_getLastModified_0 [this]
  (let []
        (JR/fget this :lastModified)))

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)))
(JR/signature 'StoreFront :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setBasketName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :basketName @l_value)))
(JR/signature 'StoreFront :jm_setBasketName_1 "Ljava/lang/String;" 'jm_setBasketName_1)

    
(defn jm_setHomeHostName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :homeHostName @l_value)))
(JR/signature 'StoreFront :jm_setHomeHostName_1 "Ljava/lang/String;" 'jm_setHomeHostName_1)

    
(defn jm_setHomeHostNamePath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :homeHostNamePath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setHomeHostNamePath_1 "Ljava/lang/String;" 'jm_setHomeHostNamePath_1)

    
(defn jm_setHostName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :hostName @l_value)))
(JR/signature 'StoreFront :jm_setHostName_1 "Ljava/lang/String;" 'jm_setHostName_1)

    
(defn jm_setHostNamePath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :hostNamePath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setHostNamePath_1 "Ljava/lang/String;" 'jm_setHostNamePath_1)

    
(defn jm_setTestHomeHostName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testHomeHostName @l_value)))
(JR/signature 'StoreFront :jm_setTestHomeHostName_1 "Ljava/lang/String;" 'jm_setTestHomeHostName_1)

    
(defn jm_setTestHomeHostNamePath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testHomeHostNamePath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setTestHomeHostNamePath_1 "Ljava/lang/String;" 'jm_setTestHomeHostNamePath_1)

    
(defn jm_setTestHostName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testHostName @l_value)))
(JR/signature 'StoreFront :jm_setTestHostName_1 "Ljava/lang/String;" 'jm_setTestHostName_1)

    
(defn jm_setTestHostNamePath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testHostNamePath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setTestHostNamePath_1 "Ljava/lang/String;" 'jm_setTestHostNamePath_1)

    
(defn jm_setImagePath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :imagePath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setImagePath_1 "Ljava/lang/String;" 'jm_setImagePath_1)

    
(defn jm_setStaticPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :staticPath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setStaticPath_1 "Ljava/lang/String;" 'jm_setStaticPath_1)

    
(defn jm_setCategoryPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :categoryPath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setCategoryPath_1 "Ljava/lang/String;" 'jm_setCategoryPath_1)

    
(defn jm_setSubStores_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :subStores @l_value)))
(JR/signature 'StoreFront :jm_setSubStores_1 "Ljava/lang/String;" 'jm_setSubStores_1)

    
(defn jm_setTagLocation_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :tagLocation @l_value)))
(JR/signature 'StoreFront :jm_setTagLocation_1 "Ljava/lang/String;" 'jm_setTagLocation_1)

    
(defn jm_setPackageLocation_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :packageLocation @l_value)))
(JR/signature 'StoreFront :jm_setPackageLocation_1 "Ljava/lang/String;" 'jm_setPackageLocation_1)

    
(defn jm_setInventoryControl_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :inventoryControl @l_value)))
(JR/signature 'StoreFront :jm_setInventoryControl_1 "Ljava/lang/String;" 'jm_setInventoryControl_1)

    
(defn jm_getPackageLocation_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :packageLocation @l_value)))
(JR/signature 'StoreFront :jm_getPackageLocation_1 "Ljava/lang/String;" 'jm_getPackageLocation_1)

    
(defn jm_setFtp_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :ftp @l_value)))
(JR/signature 'StoreFront :jm_setFtp_1 "Ljava/lang/String;" 'jm_setFtp_1)

    
(defn jm_setFtpUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :ftpUserName @l_value)))
(JR/signature 'StoreFront :jm_setFtpUserName_1 "Ljava/lang/String;" 'jm_setFtpUserName_1)

    
(defn jm_setFtpPassword_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :ftpPassword @l_value)))
(JR/signature 'StoreFront :jm_setFtpPassword_1 "Ljava/lang/String;" 'jm_setFtpPassword_1)

    
(defn jm_setTestFtp_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testFtp @l_value)))
(JR/signature 'StoreFront :jm_setTestFtp_1 "Ljava/lang/String;" 'jm_setTestFtp_1)

    
(defn jm_setTestFtpUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testFtpUserName @l_value)))
(JR/signature 'StoreFront :jm_setTestFtpUserName_1 "Ljava/lang/String;" 'jm_setTestFtpUserName_1)

    
(defn jm_setTestFtpPassword_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testFtpPassword @l_value)))
(JR/signature 'StoreFront :jm_setTestFtpPassword_1 "Ljava/lang/String;" 'jm_setTestFtpPassword_1)

    
(defn jm_setTimeCreated_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :timeCreated @l_value)))
(JR/signature 'StoreFront :jm_setTimeCreated_1 "Ljava/lang/String;" 'jm_setTimeCreated_1)

    
(defn jm_setLastModified_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :lastModified @l_value)))
(JR/signature 'StoreFront :jm_setLastModified_1 "Ljava/lang/String;" 'jm_setLastModified_1)

    
(defn jm_setFtpPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :ftpPath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setFtpPath_1 "Ljava/lang/String;" 'jm_setFtpPath_1)

    
(defn jm_setTestFtpPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testFtpPath (AbPath/jnew_2 @l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))
(JR/signature 'StoreFront :jm_setTestFtpPath_1 "Ljava/lang/String;" 'jm_setTestFtpPath_1)

    
(defn jm_createDirectories_0 [this]
  (let [ l_storeAbPath (volatile! nil)](JR/method
        (vreset! l_storeAbPath (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s (JR/invoke this :jm_getCurrentHomeHostNamePath_0))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (if (not (JR/invoke (JR/fget this :directory) :jm_create_1 @l_storeAbPath))
            (do
            (JR/jreturn false)))
        (if (not (JR/invoke (JR/fget this :directory) :jm_create_1 (AbPath/jnew_2 (JR/add @l_storeAbPath (JR/invoke this :jm_getCategoryPath_0)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
            (do
            (JR/jreturn false)))
        (if (not (JR/invoke (JR/fget this :directory) :jm_create_1 (AbPath/jnew_2 (JR/add @l_storeAbPath (JR/invoke this :jm_getStaticPath_0)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
            (do
            (JR/jreturn false)))
        true)))

    
(defn jm_install_2 [this p_current p_total]
  (let [ l_current (volatile! p_current) l_total (volatile! p_total) l_stringBuffer (volatile! nil) l_viewPath (volatile! nil) l_fromDirectoryAbPath (volatile! nil) l_fromSpecialDirectoryAbPath (volatile! nil) l_toDirectoryAbPath (volatile! nil) l_viewTotal (volatile! nil) l_installTotal (volatile! nil) l_file (volatile! nil) l_halfViewTotal (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (not (JR/invoke this :jm_createDirectories_0))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Unable to create store directories"))))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
            (vreset! l_viewPath (JR/to-string-of @l_stringBuffer))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_viewPath)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :INSTALLPATH))
            (vreset! l_fromDirectoryAbPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_viewPath)
            (JR/invoke @l_stringBuffer :jm_append_1 "special")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
            (vreset! l_fromSpecialDirectoryAbPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_viewPath)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
            (vreset! l_toDirectoryAbPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (if (== @l_current 0)
                (do
                (if (not (JR/invoke (JR/fget this :directory) :jm_create_1 @l_toDirectoryAbPath))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Unable to create store view directory: ") (JR/s (JR/to-string-of @l_toDirectoryAbPath)))))))))
            (vreset! l_viewTotal (JR/idiv (JR/imul @l_total 85) 100))
            (vreset! l_installTotal (JR/idiv (JR/imul @l_total 93) 100))
            (if (< @l_current @l_viewTotal)
                (do
                (vreset! l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_fromSpecialDirectoryAbPath))
                (if (JR/invoke @l_file :jm_isDirectory_0)
                    (do
                    (vreset! l_halfViewTotal (JR/idiv @l_viewTotal 2))
                    (if (< @l_current @l_halfViewTotal)
                        (do
                        (JR/invoke this :jm_installViews_4 @l_fromSpecialDirectoryAbPath @l_toDirectoryAbPath @l_current @l_halfViewTotal))
                        (if (< @l_current @l_viewTotal)
                        (do
                        (JR/invoke this :jm_installViews_4 @l_fromDirectoryAbPath @l_toDirectoryAbPath (int (JR/unchecked-subtract @l_current @l_halfViewTotal)) (int (JR/unchecked-subtract @l_viewTotal @l_halfViewTotal)))))))
                    (do
                    (JR/invoke this :jm_installViews_4 @l_fromDirectoryAbPath @l_toDirectoryAbPath @l_current @l_viewTotal))))
                (if (< @l_current @l_installTotal)
                (do
                (JR/invoke this :jm_installResources_3 @l_fromDirectoryAbPath (int (JR/unchecked-subtract @l_current @l_viewTotal)) (int (JR/unchecked-subtract @l_installTotal @l_viewTotal))))
                (do
                (JR/invoke this :jm_installMedia_3 @l_fromDirectoryAbPath (int (JR/unchecked-subtract @l_current @l_installTotal)) (int (JR/unchecked-subtract @l_total @l_installTotal)))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "install()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'StoreFront :jm_install_2 "II" 'jm_install_2)

    
(defn jm_installViews_4 [this p_fromDirectoryAbPath p_toDirectoryAbPath p_current p_total]
  (let [ l_fromDirectoryAbPath (volatile! p_fromDirectoryAbPath) l_toDirectoryAbPath (volatile! p_toDirectoryAbPath) l_current (volatile! p_current) l_total (volatile! p_total)]
        (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_copyDirectoryPortion_6 @l_fromDirectoryAbPath @l_toDirectoryAbPath true false @l_current @l_total)))
(JR/signature 'StoreFront :jm_installViews_4 "Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;II" 'jm_installViews_4)

    
(defn jm_installResources_3 [this p_fromDirectoryAbPath p_current p_total]
  (let [ l_fromDirectoryAbPath (volatile! p_fromDirectoryAbPath) l_current (volatile! p_current) l_total (volatile! p_total) l_stringBuffer (volatile! nil) l_installCategoryAbPath (volatile! nil) l_categoryAbPath (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_fromDirectoryAbPath))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 "Resources")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (vreset! l_installCategoryAbPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getCurrentHomeHostNamePath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getCategoryPath_0))
        (vreset! l_categoryAbPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_copyDirectoryPortion_6 @l_installCategoryAbPath @l_categoryAbPath true false @l_current @l_total)))
(JR/signature 'StoreFront :jm_installResources_3 "Lorg/allbinary/logic/io/path/AbPath;II" 'jm_installResources_3)

    
(defn jm_installMedia_3 [this p_fromDirectoryAbPath p_current p_total]
  (let [ l_fromDirectoryAbPath (volatile! p_fromDirectoryAbPath) l_current (volatile! p_current) l_total (volatile! p_total) l_stringBuffer (volatile! nil) l_viewStoreImagesDirectoryAbPath (volatile! nil) l_storeAbPath (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_fromDirectoryAbPath))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :TEMPLATEPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 "images")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (vreset! l_viewStoreImagesDirectoryAbPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (vreset! l_storeAbPath (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s (JR/invoke this :jm_getCurrentHomeHostNamePath_0))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_copyDirectoryPortion_6 @l_viewStoreImagesDirectoryAbPath @l_storeAbPath true false @l_current @l_total)))
(JR/signature 'StoreFront :jm_installMedia_3 "Lorg/allbinary/logic/io/path/AbPath;II" 'jm_installMedia_3)

    
(defn jm_toVector_0 [this]
  (let [ l_dataVector (volatile! nil) l_contextConfigurationDomDocumentMapping (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_dataVector (BasicArrayListD/jnew_0))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :name))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :homeHostName))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :homeHostNamePath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :hostName))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :hostNamePath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :testHomeHostName))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :testHomeHostNamePath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :testHostName))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :testHostNamePath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :imagePath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :staticPath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :categoryPath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :inventoryControl))
        (vreset! l_contextConfigurationDomDocumentMapping (ContextConfigurationDomDocumentMapping/jnew_1 (JR/invoke this :jm_getContextConfigurationInterface_0)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/invoke @l_contextConfigurationDomDocumentMapping :jm_toDomDocumentString_0))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :subStores))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :tagLocation))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :packageLocation))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :ftp))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :ftpPath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :ftpUserName))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :ftpPassword))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :testFtp))
        (JR/invoke @l_dataVector :jm_add_1 (JR/to-string-of (JR/fget this :testFtpPath)))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :testFtpUserName))
        (JR/invoke @l_dataVector :jm_add_1 (JR/fget this :testFtpPassword))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_dataVector :jm_add_1 @l_time)
        (JR/invoke @l_dataVector :jm_add_1 @l_time)
        @l_dataVector))

    
(defn jm_toHashMap_0 [this]
  (let [ l_storeFrontData (volatile! nil) l_dataHashMap (volatile! nil) l_contextConfigurationDomDocumentMapping (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_storeFrontData (JR/scall 'StoreFrontData :jm_getInstance_0))
        (vreset! l_dataHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :NAME) (JR/fget this :name))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :HOMEHOSTNAME) (JR/fget this :homeHostName))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :HOMEHOSTNAMEPATH) (JR/to-string-of (JR/fget this :homeHostNamePath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :HOSTNAME) (JR/fget this :hostName))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :HOSTNAMEPATH) (JR/to-string-of (JR/fget this :hostNamePath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TESTHOMEHOSTNAME) (JR/fget this :testHomeHostName))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TESTHOMEHOSTNAMEPATH) (JR/to-string-of (JR/fget this :testHomeHostNamePath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TESTHOSTNAME) (JR/fget this :testHostName))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TESTHOSTNAMEPATH) (JR/to-string-of (JR/fget this :testHostNamePath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :IMAGEPATH) (JR/to-string-of (JR/fget this :imagePath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :STATICPATH) (JR/to-string-of (JR/fget this :staticPath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :CATEGORYPATH) (JR/to-string-of (JR/fget this :categoryPath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :INVENTORYCONTROL) (JR/fget this :inventoryControl))
        (vreset! l_contextConfigurationDomDocumentMapping (ContextConfigurationDomDocumentMapping/jnew_1 (JR/invoke this :jm_getContextConfigurationInterface_0)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :CONFIGURATION) (JR/invoke @l_contextConfigurationDomDocumentMapping :jm_toDomDocumentString_0))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :SUBSTORES) (JR/fget this :subStores))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TAGLOCATION) (JR/fget this :tagLocation))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :PACKAGELOCATION) (JR/fget this :packageLocation))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :FTP) (JR/fget this :ftp))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :FTPPATH) (JR/to-string-of (JR/fget this :ftpPath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :FTPUSERNAME) (JR/fget this :ftpUserName))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :FTPPASSWORD) (JR/fget this :ftpPassword))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TESTFTP) (JR/fget this :testFtp))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TESTFTPPATH) (JR/to-string-of (JR/fget this :testFtpPath)))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TESTFTPUSERNAME) (JR/fget this :testFtpUserName))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget @l_storeFrontData :TESTFTPPASSWORD) (JR/fget this :testFtpPassword))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_dataHashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        @l_dataHashMap))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getName_0)))

    
(defn jm_getContextConfigurationInterface_0 [this]
  (let []
        (JR/fget this :contextConfigurationInterface)))

    
(defn jm_setContextConfigurationInterface_1 [this p_contextConfigurationInterface]
  (let [ l_contextConfigurationInterface (volatile! p_contextConfigurationInterface)]
        (JR/fset this :contextConfigurationInterface @l_contextConfigurationInterface)))
(JR/signature 'StoreFront :jm_setContextConfigurationInterface_1 "Lorg/allbinary/business/context/configuration/ContextConfigurationInterface;" 'jm_setContextConfigurationInterface_1)



