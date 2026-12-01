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
;; package org.allbinary.servlet.file

(ns UploadFileServlet (:require-macros [JR]))

(JR/register 'UploadFileServlet 'javax.servlet.http.HttpServlet '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :requestHashMap nil)
  (JR/fdefault this :fileName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'javax.servlet.http.HttpServlet [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'UploadFileServlet)] (jinit_0 o) o))

    
(defn jm_processRequest_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response) l_isError (volatile! nil) l_inputStream (volatile! nil) l_filePath (volatile! nil) l_hashMap (volatile! nil) l_authenticationHelper (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_isError false)
        (vreset! l_inputStream nil)
        (try (do
            (JR/invoke (JR/scall 'BlisketServletUtil :jm_getInstance_0) :jm_init_1 @l_request)
            (JR/fset this :requestHashMap (JR/invoke (MultipartRequestParams/jnew_1 @l_request) :jm_toHashMap_0))
            (vreset! l_filePath (JR/invoke (JR/fget this :requestHashMap) :jm_get_1 (JR/fget (JR/scall 'FileUploadData :jm_getInstance_0) :UPLOAD_TO_FILE_PATH)))
            (if (nil? @l_filePath)
                (do
                (vreset! l_isError true)
                (JR/invoke @l_response :jm_sendError_1 javax.servlet.http.HttpServletResponse/SC_NOT_FOUND)
                (JR/jreturn)))
            (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_authenticationHelper (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 @l_hashMap @l_request))
            (if (JR/invoke @l_authenticationHelper :jm_isAuthenticated_0)
                (do
                (if (JR/invoke (JR/scall 'AuthenticationHelperUtil :jm_getInstance_0) :jm_isAuthorized_2 @l_authenticationHelper @l_filePath)
                    (do
                    (JR/invoke this :jm_saveFile_1 @l_filePath)
                    (JR/invoke @l_response :jm_setContentType_1 "text/plain")
                    (JR/invoke (JR/invoke @l_response :jm_getOutputStream_0) :jm_write_1 (JR/invoke "OK!" :jm_getBytes_0)))
                    (do
                    (vreset! l_isError true)
                    (JR/invoke @l_response :jm_sendError_2 javax.servlet.http.HttpServletResponse/SC_UNAUTHORIZED "You are not Authorized"))))
                (do
                (vreset! l_isError true)
                (JR/invoke @l_response :jm_sendError_2 javax.servlet.http.HttpServletResponse/SC_UNAUTHORIZED "Please Login"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processRequest()" @l_e)))
            (vreset! l_isError true)
            (JR/invoke @l_response :jm_sendError_1 javax.servlet.http.HttpServletResponse/SC_NOT_FOUND)) :else (throw jt))))
            (finally
            (if (not @l_isError)
                (do
                (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 (JR/invoke @l_response :jm_getOutputStream_0))))
            (if (not (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_inputStream))
                (do
                nil)))))))
(JR/signature 'UploadFileServlet :jm_processRequest_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_processRequest_2)

    
(defn jm_saveFile_1 [this p_filePath]
  (let [ l_filePath (volatile! p_filePath) l_fileOutputStream (volatile! nil) l_fileItem (volatile! nil) l_file (volatile! nil) l_stringBuffer (volatile! nil) l_byteArray (volatile! nil)]
        (vreset! l_fileOutputStream nil)
        (try (do
            (vreset! l_fileItem (JR/invoke (JR/fget this :requestHashMap) :jm_get_1 (JR/fget (JR/scall 'FileUploadData :jm_getInstance_0) :FILE_DATA)))
            (if (and (some? @l_fileItem) (> (JR/invoke @l_fileItem :jm_getSize_0) 1))
                (do
                (JR/fset this :fileName (JR/invoke (JR/scall 'HttpRequestUtil :jm_getInstance_0) :jm_generateFileName_1 (JR/invoke @l_fileItem :jm_getName_0)))
                (if (or (JR/invoke @l_filePath :jm_endsWith_1 "/") (JR/invoke @l_filePath :jm_endsWith_1 "\\"))
                    (do
                    (vreset! l_filePath (str (JR/s @l_filePath) (JR/s (JR/fget this :fileName))))))
                (vreset! l_file (JR/scall 'AbFile :jm_createAbFile_1 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s @l_filePath))))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Uploaded File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :fileName))
                    (JR/invoke @l_stringBuffer :jm_append_1 " New File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getPath_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "saveFile()")))
                (JR/scall 'HttpFileUploadUtil :jm_log_1 @l_fileItem)
                (vreset! l_byteArray (JR/invoke @l_fileItem :jm_get_0))
                (if (JR/invoke @l_file :jm_isFile_0)
                    (do
                    (JR/invoke @l_file :jm_delete_0)
                    (JR/invoke @l_file :jm_createNewFile_0)))
                (vreset! l_fileOutputStream (JR/scall 'AbFileOutputStream :jm_createFromAbFile_1 @l_file))
                (JR/invoke @l_fileOutputStream :jm_write_1 @l_byteArray))))
            (finally
            (if (some? @l_fileOutputStream)
                (do
                (JR/invoke @l_fileOutputStream :jm_close_0)))))))
(JR/signature 'UploadFileServlet :jm_saveFile_1 "Ljava/lang/String;" 'jm_saveFile_1)

    
(defn jm_doGet_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response)]
        (JR/invoke this :jm_processRequest_2 @l_request @l_response)))
(JR/signature 'UploadFileServlet :jm_doGet_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_doGet_2)

    
(defn jm_doPost_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response)]
        (JR/invoke this :jm_processRequest_2 @l_request @l_response)))
(JR/signature 'UploadFileServlet :jm_doPost_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_doPost_2)

    
(defn jm_getServletInfo_0 [this]
  (let []
        "Upload Cloud Files"))



